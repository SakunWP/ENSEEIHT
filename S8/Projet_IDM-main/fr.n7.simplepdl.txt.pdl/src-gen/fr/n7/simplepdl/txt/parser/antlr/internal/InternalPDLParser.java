package fr.n7.simplepdl.txt.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import fr.n7.simplepdl.txt.services.PDLGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalPDLParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'Process'", "'{'", "'processElements'", "','", "'}'", "'WorkDefinition'", "'linksToPredecessors'", "'('", "')'", "'linksToSuccessors'", "'WorkSequence'", "'linkType'", "'predecessor'", "'successor'", "'usedressource'", "'Guidance'", "'text'", "'element'", "'UsedRessource'", "'usedQuantity'", "'ressource'", "'-'", "'Ressource'", "'quantity'", "'startToStart'", "'finishToStart'", "'startToFinish'", "'finishToFinish'"
    };
    public static final int RULE_STRING=4;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__37=37;
    public static final int T__16=16;
    public static final int T__38=38;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__34=34;
    public static final int T__13=13;
    public static final int T__35=35;
    public static final int T__14=14;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=5;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalPDLParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalPDLParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalPDLParser.tokenNames; }
    public String getGrammarFileName() { return "InternalPDL.g"; }



     	private PDLGrammarAccess grammarAccess;

        public InternalPDLParser(TokenStream input, PDLGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Process";
       	}

       	@Override
       	protected PDLGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleProcess"
    // InternalPDL.g:65:1: entryRuleProcess returns [EObject current=null] : iv_ruleProcess= ruleProcess EOF ;
    public final EObject entryRuleProcess() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleProcess = null;


        try {
            // InternalPDL.g:65:48: (iv_ruleProcess= ruleProcess EOF )
            // InternalPDL.g:66:2: iv_ruleProcess= ruleProcess EOF
            {
             newCompositeNode(grammarAccess.getProcessRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleProcess=ruleProcess();

            state._fsp--;

             current =iv_ruleProcess; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleProcess"


    // $ANTLR start "ruleProcess"
    // InternalPDL.g:72:1: ruleProcess returns [EObject current=null] : ( () otherlv_1= 'Process' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'processElements' otherlv_5= '{' ( (lv_processElements_6_0= ruleProcessElement ) ) (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )* otherlv_9= '}' )? otherlv_10= '}' ) ;
    public final EObject ruleProcess() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        AntlrDatatypeRuleToken lv_name_2_0 = null;

        EObject lv_processElements_6_0 = null;

        EObject lv_processElements_8_0 = null;



        	enterRule();

        try {
            // InternalPDL.g:78:2: ( ( () otherlv_1= 'Process' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'processElements' otherlv_5= '{' ( (lv_processElements_6_0= ruleProcessElement ) ) (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )* otherlv_9= '}' )? otherlv_10= '}' ) )
            // InternalPDL.g:79:2: ( () otherlv_1= 'Process' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'processElements' otherlv_5= '{' ( (lv_processElements_6_0= ruleProcessElement ) ) (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )* otherlv_9= '}' )? otherlv_10= '}' )
            {
            // InternalPDL.g:79:2: ( () otherlv_1= 'Process' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'processElements' otherlv_5= '{' ( (lv_processElements_6_0= ruleProcessElement ) ) (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )* otherlv_9= '}' )? otherlv_10= '}' )
            // InternalPDL.g:80:3: () otherlv_1= 'Process' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'processElements' otherlv_5= '{' ( (lv_processElements_6_0= ruleProcessElement ) ) (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )* otherlv_9= '}' )? otherlv_10= '}'
            {
            // InternalPDL.g:80:3: ()
            // InternalPDL.g:81:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getProcessAccess().getProcessAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getProcessAccess().getProcessKeyword_1());
            		
            // InternalPDL.g:91:3: ( (lv_name_2_0= ruleEString ) )
            // InternalPDL.g:92:4: (lv_name_2_0= ruleEString )
            {
            // InternalPDL.g:92:4: (lv_name_2_0= ruleEString )
            // InternalPDL.g:93:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getProcessAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_4);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getProcessRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"fr.n7.simplepdl.txt.PDL.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_3, grammarAccess.getProcessAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalPDL.g:114:3: (otherlv_4= 'processElements' otherlv_5= '{' ( (lv_processElements_6_0= ruleProcessElement ) ) (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )* otherlv_9= '}' )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==13) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalPDL.g:115:4: otherlv_4= 'processElements' otherlv_5= '{' ( (lv_processElements_6_0= ruleProcessElement ) ) (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )* otherlv_9= '}'
                    {
                    otherlv_4=(Token)match(input,13,FOLLOW_4); 

                    				newLeafNode(otherlv_4, grammarAccess.getProcessAccess().getProcessElementsKeyword_4_0());
                    			
                    otherlv_5=(Token)match(input,12,FOLLOW_6); 

                    				newLeafNode(otherlv_5, grammarAccess.getProcessAccess().getLeftCurlyBracketKeyword_4_1());
                    			
                    // InternalPDL.g:123:4: ( (lv_processElements_6_0= ruleProcessElement ) )
                    // InternalPDL.g:124:5: (lv_processElements_6_0= ruleProcessElement )
                    {
                    // InternalPDL.g:124:5: (lv_processElements_6_0= ruleProcessElement )
                    // InternalPDL.g:125:6: lv_processElements_6_0= ruleProcessElement
                    {

                    						newCompositeNode(grammarAccess.getProcessAccess().getProcessElementsProcessElementParserRuleCall_4_2_0());
                    					
                    pushFollow(FOLLOW_7);
                    lv_processElements_6_0=ruleProcessElement();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getProcessRule());
                    						}
                    						add(
                    							current,
                    							"processElements",
                    							lv_processElements_6_0,
                    							"fr.n7.simplepdl.txt.PDL.ProcessElement");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalPDL.g:142:4: (otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) ) )*
                    loop1:
                    do {
                        int alt1=2;
                        int LA1_0 = input.LA(1);

                        if ( (LA1_0==14) ) {
                            alt1=1;
                        }


                        switch (alt1) {
                    	case 1 :
                    	    // InternalPDL.g:143:5: otherlv_7= ',' ( (lv_processElements_8_0= ruleProcessElement ) )
                    	    {
                    	    otherlv_7=(Token)match(input,14,FOLLOW_6); 

                    	    					newLeafNode(otherlv_7, grammarAccess.getProcessAccess().getCommaKeyword_4_3_0());
                    	    				
                    	    // InternalPDL.g:147:5: ( (lv_processElements_8_0= ruleProcessElement ) )
                    	    // InternalPDL.g:148:6: (lv_processElements_8_0= ruleProcessElement )
                    	    {
                    	    // InternalPDL.g:148:6: (lv_processElements_8_0= ruleProcessElement )
                    	    // InternalPDL.g:149:7: lv_processElements_8_0= ruleProcessElement
                    	    {

                    	    							newCompositeNode(grammarAccess.getProcessAccess().getProcessElementsProcessElementParserRuleCall_4_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_7);
                    	    lv_processElements_8_0=ruleProcessElement();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getProcessRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"processElements",
                    	    								lv_processElements_8_0,
                    	    								"fr.n7.simplepdl.txt.PDL.ProcessElement");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop1;
                        }
                    } while (true);

                    otherlv_9=(Token)match(input,15,FOLLOW_8); 

                    				newLeafNode(otherlv_9, grammarAccess.getProcessAccess().getRightCurlyBracketKeyword_4_4());
                    			

                    }
                    break;

            }

            otherlv_10=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getProcessAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleProcess"


    // $ANTLR start "entryRuleProcessElement"
    // InternalPDL.g:180:1: entryRuleProcessElement returns [EObject current=null] : iv_ruleProcessElement= ruleProcessElement EOF ;
    public final EObject entryRuleProcessElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleProcessElement = null;


        try {
            // InternalPDL.g:180:55: (iv_ruleProcessElement= ruleProcessElement EOF )
            // InternalPDL.g:181:2: iv_ruleProcessElement= ruleProcessElement EOF
            {
             newCompositeNode(grammarAccess.getProcessElementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleProcessElement=ruleProcessElement();

            state._fsp--;

             current =iv_ruleProcessElement; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleProcessElement"


    // $ANTLR start "ruleProcessElement"
    // InternalPDL.g:187:1: ruleProcessElement returns [EObject current=null] : (this_WorkDefinition_0= ruleWorkDefinition | this_WorkSequence_1= ruleWorkSequence | this_Guidance_2= ruleGuidance ) ;
    public final EObject ruleProcessElement() throws RecognitionException {
        EObject current = null;

        EObject this_WorkDefinition_0 = null;

        EObject this_WorkSequence_1 = null;

        EObject this_Guidance_2 = null;



        	enterRule();

        try {
            // InternalPDL.g:193:2: ( (this_WorkDefinition_0= ruleWorkDefinition | this_WorkSequence_1= ruleWorkSequence | this_Guidance_2= ruleGuidance ) )
            // InternalPDL.g:194:2: (this_WorkDefinition_0= ruleWorkDefinition | this_WorkSequence_1= ruleWorkSequence | this_Guidance_2= ruleGuidance )
            {
            // InternalPDL.g:194:2: (this_WorkDefinition_0= ruleWorkDefinition | this_WorkSequence_1= ruleWorkSequence | this_Guidance_2= ruleGuidance )
            int alt3=3;
            switch ( input.LA(1) ) {
            case 16:
                {
                alt3=1;
                }
                break;
            case 21:
                {
                alt3=2;
                }
                break;
            case 26:
                {
                alt3=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalPDL.g:195:3: this_WorkDefinition_0= ruleWorkDefinition
                    {

                    			newCompositeNode(grammarAccess.getProcessElementAccess().getWorkDefinitionParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_WorkDefinition_0=ruleWorkDefinition();

                    state._fsp--;


                    			current = this_WorkDefinition_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalPDL.g:204:3: this_WorkSequence_1= ruleWorkSequence
                    {

                    			newCompositeNode(grammarAccess.getProcessElementAccess().getWorkSequenceParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_WorkSequence_1=ruleWorkSequence();

                    state._fsp--;


                    			current = this_WorkSequence_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalPDL.g:213:3: this_Guidance_2= ruleGuidance
                    {

                    			newCompositeNode(grammarAccess.getProcessElementAccess().getGuidanceParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Guidance_2=ruleGuidance();

                    state._fsp--;


                    			current = this_Guidance_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleProcessElement"


    // $ANTLR start "entryRuleEString"
    // InternalPDL.g:225:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalPDL.g:225:47: (iv_ruleEString= ruleEString EOF )
            // InternalPDL.g:226:2: iv_ruleEString= ruleEString EOF
            {
             newCompositeNode(grammarAccess.getEStringRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEString=ruleEString();

            state._fsp--;

             current =iv_ruleEString.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEString"


    // $ANTLR start "ruleEString"
    // InternalPDL.g:232:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalPDL.g:238:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalPDL.g:239:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalPDL.g:239:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==RULE_STRING) ) {
                alt4=1;
            }
            else if ( (LA4_0==RULE_ID) ) {
                alt4=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }
            switch (alt4) {
                case 1 :
                    // InternalPDL.g:240:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalPDL.g:248:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_1);
                    		

                    			newLeafNode(this_ID_1, grammarAccess.getEStringAccess().getIDTerminalRuleCall_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleWorkDefinition"
    // InternalPDL.g:259:1: entryRuleWorkDefinition returns [EObject current=null] : iv_ruleWorkDefinition= ruleWorkDefinition EOF ;
    public final EObject entryRuleWorkDefinition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWorkDefinition = null;


        try {
            // InternalPDL.g:259:55: (iv_ruleWorkDefinition= ruleWorkDefinition EOF )
            // InternalPDL.g:260:2: iv_ruleWorkDefinition= ruleWorkDefinition EOF
            {
             newCompositeNode(grammarAccess.getWorkDefinitionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWorkDefinition=ruleWorkDefinition();

            state._fsp--;

             current =iv_ruleWorkDefinition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleWorkDefinition"


    // $ANTLR start "ruleWorkDefinition"
    // InternalPDL.g:266:1: ruleWorkDefinition returns [EObject current=null] : ( () otherlv_1= 'WorkDefinition' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'linksToPredecessors' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? (otherlv_10= 'linksToSuccessors' otherlv_11= '(' ( ( ruleEString ) ) (otherlv_13= ',' ( ( ruleEString ) ) )* otherlv_15= ')' )? otherlv_16= '}' ) ;
    public final EObject ruleWorkDefinition() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        AntlrDatatypeRuleToken lv_name_2_0 = null;



        	enterRule();

        try {
            // InternalPDL.g:272:2: ( ( () otherlv_1= 'WorkDefinition' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'linksToPredecessors' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? (otherlv_10= 'linksToSuccessors' otherlv_11= '(' ( ( ruleEString ) ) (otherlv_13= ',' ( ( ruleEString ) ) )* otherlv_15= ')' )? otherlv_16= '}' ) )
            // InternalPDL.g:273:2: ( () otherlv_1= 'WorkDefinition' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'linksToPredecessors' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? (otherlv_10= 'linksToSuccessors' otherlv_11= '(' ( ( ruleEString ) ) (otherlv_13= ',' ( ( ruleEString ) ) )* otherlv_15= ')' )? otherlv_16= '}' )
            {
            // InternalPDL.g:273:2: ( () otherlv_1= 'WorkDefinition' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'linksToPredecessors' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? (otherlv_10= 'linksToSuccessors' otherlv_11= '(' ( ( ruleEString ) ) (otherlv_13= ',' ( ( ruleEString ) ) )* otherlv_15= ')' )? otherlv_16= '}' )
            // InternalPDL.g:274:3: () otherlv_1= 'WorkDefinition' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'linksToPredecessors' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? (otherlv_10= 'linksToSuccessors' otherlv_11= '(' ( ( ruleEString ) ) (otherlv_13= ',' ( ( ruleEString ) ) )* otherlv_15= ')' )? otherlv_16= '}'
            {
            // InternalPDL.g:274:3: ()
            // InternalPDL.g:275:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getWorkDefinitionAccess().getWorkDefinitionAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,16,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getWorkDefinitionAccess().getWorkDefinitionKeyword_1());
            		
            // InternalPDL.g:285:3: ( (lv_name_2_0= ruleEString ) )
            // InternalPDL.g:286:4: (lv_name_2_0= ruleEString )
            {
            // InternalPDL.g:286:4: (lv_name_2_0= ruleEString )
            // InternalPDL.g:287:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getWorkDefinitionAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_4);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getWorkDefinitionRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"fr.n7.simplepdl.txt.PDL.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getWorkDefinitionAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalPDL.g:308:3: (otherlv_4= 'linksToPredecessors' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==17) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalPDL.g:309:4: otherlv_4= 'linksToPredecessors' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')'
                    {
                    otherlv_4=(Token)match(input,17,FOLLOW_10); 

                    				newLeafNode(otherlv_4, grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsKeyword_4_0());
                    			
                    otherlv_5=(Token)match(input,18,FOLLOW_3); 

                    				newLeafNode(otherlv_5, grammarAccess.getWorkDefinitionAccess().getLeftParenthesisKeyword_4_1());
                    			
                    // InternalPDL.g:317:4: ( ( ruleEString ) )
                    // InternalPDL.g:318:5: ( ruleEString )
                    {
                    // InternalPDL.g:318:5: ( ruleEString )
                    // InternalPDL.g:319:6: ruleEString
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getWorkDefinitionRule());
                    						}
                    					

                    						newCompositeNode(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceCrossReference_4_2_0());
                    					
                    pushFollow(FOLLOW_11);
                    ruleEString();

                    state._fsp--;


                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalPDL.g:333:4: (otherlv_7= ',' ( ( ruleEString ) ) )*
                    loop5:
                    do {
                        int alt5=2;
                        int LA5_0 = input.LA(1);

                        if ( (LA5_0==14) ) {
                            alt5=1;
                        }


                        switch (alt5) {
                    	case 1 :
                    	    // InternalPDL.g:334:5: otherlv_7= ',' ( ( ruleEString ) )
                    	    {
                    	    otherlv_7=(Token)match(input,14,FOLLOW_3); 

                    	    					newLeafNode(otherlv_7, grammarAccess.getWorkDefinitionAccess().getCommaKeyword_4_3_0());
                    	    				
                    	    // InternalPDL.g:338:5: ( ( ruleEString ) )
                    	    // InternalPDL.g:339:6: ( ruleEString )
                    	    {
                    	    // InternalPDL.g:339:6: ( ruleEString )
                    	    // InternalPDL.g:340:7: ruleEString
                    	    {

                    	    							if (current==null) {
                    	    								current = createModelElement(grammarAccess.getWorkDefinitionRule());
                    	    							}
                    	    						

                    	    							newCompositeNode(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceCrossReference_4_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_11);
                    	    ruleEString();

                    	    state._fsp--;


                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop5;
                        }
                    } while (true);

                    otherlv_9=(Token)match(input,19,FOLLOW_12); 

                    				newLeafNode(otherlv_9, grammarAccess.getWorkDefinitionAccess().getRightParenthesisKeyword_4_4());
                    			

                    }
                    break;

            }

            // InternalPDL.g:360:3: (otherlv_10= 'linksToSuccessors' otherlv_11= '(' ( ( ruleEString ) ) (otherlv_13= ',' ( ( ruleEString ) ) )* otherlv_15= ')' )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==20) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalPDL.g:361:4: otherlv_10= 'linksToSuccessors' otherlv_11= '(' ( ( ruleEString ) ) (otherlv_13= ',' ( ( ruleEString ) ) )* otherlv_15= ')'
                    {
                    otherlv_10=(Token)match(input,20,FOLLOW_10); 

                    				newLeafNode(otherlv_10, grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsKeyword_5_0());
                    			
                    otherlv_11=(Token)match(input,18,FOLLOW_3); 

                    				newLeafNode(otherlv_11, grammarAccess.getWorkDefinitionAccess().getLeftParenthesisKeyword_5_1());
                    			
                    // InternalPDL.g:369:4: ( ( ruleEString ) )
                    // InternalPDL.g:370:5: ( ruleEString )
                    {
                    // InternalPDL.g:370:5: ( ruleEString )
                    // InternalPDL.g:371:6: ruleEString
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getWorkDefinitionRule());
                    						}
                    					

                    						newCompositeNode(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceCrossReference_5_2_0());
                    					
                    pushFollow(FOLLOW_11);
                    ruleEString();

                    state._fsp--;


                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalPDL.g:385:4: (otherlv_13= ',' ( ( ruleEString ) ) )*
                    loop7:
                    do {
                        int alt7=2;
                        int LA7_0 = input.LA(1);

                        if ( (LA7_0==14) ) {
                            alt7=1;
                        }


                        switch (alt7) {
                    	case 1 :
                    	    // InternalPDL.g:386:5: otherlv_13= ',' ( ( ruleEString ) )
                    	    {
                    	    otherlv_13=(Token)match(input,14,FOLLOW_3); 

                    	    					newLeafNode(otherlv_13, grammarAccess.getWorkDefinitionAccess().getCommaKeyword_5_3_0());
                    	    				
                    	    // InternalPDL.g:390:5: ( ( ruleEString ) )
                    	    // InternalPDL.g:391:6: ( ruleEString )
                    	    {
                    	    // InternalPDL.g:391:6: ( ruleEString )
                    	    // InternalPDL.g:392:7: ruleEString
                    	    {

                    	    							if (current==null) {
                    	    								current = createModelElement(grammarAccess.getWorkDefinitionRule());
                    	    							}
                    	    						

                    	    							newCompositeNode(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceCrossReference_5_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_11);
                    	    ruleEString();

                    	    state._fsp--;


                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop7;
                        }
                    } while (true);

                    otherlv_15=(Token)match(input,19,FOLLOW_8); 

                    				newLeafNode(otherlv_15, grammarAccess.getWorkDefinitionAccess().getRightParenthesisKeyword_5_4());
                    			

                    }
                    break;

            }

            otherlv_16=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_16, grammarAccess.getWorkDefinitionAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleWorkDefinition"


    // $ANTLR start "entryRuleWorkSequence"
    // InternalPDL.g:420:1: entryRuleWorkSequence returns [EObject current=null] : iv_ruleWorkSequence= ruleWorkSequence EOF ;
    public final EObject entryRuleWorkSequence() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWorkSequence = null;


        try {
            // InternalPDL.g:420:53: (iv_ruleWorkSequence= ruleWorkSequence EOF )
            // InternalPDL.g:421:2: iv_ruleWorkSequence= ruleWorkSequence EOF
            {
             newCompositeNode(grammarAccess.getWorkSequenceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWorkSequence=ruleWorkSequence();

            state._fsp--;

             current =iv_ruleWorkSequence; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleWorkSequence"


    // $ANTLR start "ruleWorkSequence"
    // InternalPDL.g:427:1: ruleWorkSequence returns [EObject current=null] : (otherlv_0= 'WorkSequence' otherlv_1= '{' otherlv_2= 'linkType' ( (lv_linkType_3_0= ruleWorkSequenceType ) ) otherlv_4= 'predecessor' ( ( ruleEString ) ) otherlv_6= 'successor' ( ( ruleEString ) ) otherlv_8= 'usedressource' otherlv_9= '{' ( (lv_usedressource_10_0= ruleUsedRessource ) ) (otherlv_11= ',' ( (lv_usedressource_12_0= ruleUsedRessource ) ) )* otherlv_13= '}' otherlv_14= '}' ) ;
    public final EObject ruleWorkSequence() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Enumerator lv_linkType_3_0 = null;

        EObject lv_usedressource_10_0 = null;

        EObject lv_usedressource_12_0 = null;



        	enterRule();

        try {
            // InternalPDL.g:433:2: ( (otherlv_0= 'WorkSequence' otherlv_1= '{' otherlv_2= 'linkType' ( (lv_linkType_3_0= ruleWorkSequenceType ) ) otherlv_4= 'predecessor' ( ( ruleEString ) ) otherlv_6= 'successor' ( ( ruleEString ) ) otherlv_8= 'usedressource' otherlv_9= '{' ( (lv_usedressource_10_0= ruleUsedRessource ) ) (otherlv_11= ',' ( (lv_usedressource_12_0= ruleUsedRessource ) ) )* otherlv_13= '}' otherlv_14= '}' ) )
            // InternalPDL.g:434:2: (otherlv_0= 'WorkSequence' otherlv_1= '{' otherlv_2= 'linkType' ( (lv_linkType_3_0= ruleWorkSequenceType ) ) otherlv_4= 'predecessor' ( ( ruleEString ) ) otherlv_6= 'successor' ( ( ruleEString ) ) otherlv_8= 'usedressource' otherlv_9= '{' ( (lv_usedressource_10_0= ruleUsedRessource ) ) (otherlv_11= ',' ( (lv_usedressource_12_0= ruleUsedRessource ) ) )* otherlv_13= '}' otherlv_14= '}' )
            {
            // InternalPDL.g:434:2: (otherlv_0= 'WorkSequence' otherlv_1= '{' otherlv_2= 'linkType' ( (lv_linkType_3_0= ruleWorkSequenceType ) ) otherlv_4= 'predecessor' ( ( ruleEString ) ) otherlv_6= 'successor' ( ( ruleEString ) ) otherlv_8= 'usedressource' otherlv_9= '{' ( (lv_usedressource_10_0= ruleUsedRessource ) ) (otherlv_11= ',' ( (lv_usedressource_12_0= ruleUsedRessource ) ) )* otherlv_13= '}' otherlv_14= '}' )
            // InternalPDL.g:435:3: otherlv_0= 'WorkSequence' otherlv_1= '{' otherlv_2= 'linkType' ( (lv_linkType_3_0= ruleWorkSequenceType ) ) otherlv_4= 'predecessor' ( ( ruleEString ) ) otherlv_6= 'successor' ( ( ruleEString ) ) otherlv_8= 'usedressource' otherlv_9= '{' ( (lv_usedressource_10_0= ruleUsedRessource ) ) (otherlv_11= ',' ( (lv_usedressource_12_0= ruleUsedRessource ) ) )* otherlv_13= '}' otherlv_14= '}'
            {
            otherlv_0=(Token)match(input,21,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getWorkSequenceAccess().getWorkSequenceKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_13); 

            			newLeafNode(otherlv_1, grammarAccess.getWorkSequenceAccess().getLeftCurlyBracketKeyword_1());
            		
            otherlv_2=(Token)match(input,22,FOLLOW_14); 

            			newLeafNode(otherlv_2, grammarAccess.getWorkSequenceAccess().getLinkTypeKeyword_2());
            		
            // InternalPDL.g:447:3: ( (lv_linkType_3_0= ruleWorkSequenceType ) )
            // InternalPDL.g:448:4: (lv_linkType_3_0= ruleWorkSequenceType )
            {
            // InternalPDL.g:448:4: (lv_linkType_3_0= ruleWorkSequenceType )
            // InternalPDL.g:449:5: lv_linkType_3_0= ruleWorkSequenceType
            {

            					newCompositeNode(grammarAccess.getWorkSequenceAccess().getLinkTypeWorkSequenceTypeEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_15);
            lv_linkType_3_0=ruleWorkSequenceType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getWorkSequenceRule());
            					}
            					set(
            						current,
            						"linkType",
            						lv_linkType_3_0,
            						"fr.n7.simplepdl.txt.PDL.WorkSequenceType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,23,FOLLOW_3); 

            			newLeafNode(otherlv_4, grammarAccess.getWorkSequenceAccess().getPredecessorKeyword_4());
            		
            // InternalPDL.g:470:3: ( ( ruleEString ) )
            // InternalPDL.g:471:4: ( ruleEString )
            {
            // InternalPDL.g:471:4: ( ruleEString )
            // InternalPDL.g:472:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getWorkSequenceRule());
            					}
            				

            					newCompositeNode(grammarAccess.getWorkSequenceAccess().getPredecessorWorkDefinitionCrossReference_5_0());
            				
            pushFollow(FOLLOW_16);
            ruleEString();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_6, grammarAccess.getWorkSequenceAccess().getSuccessorKeyword_6());
            		
            // InternalPDL.g:490:3: ( ( ruleEString ) )
            // InternalPDL.g:491:4: ( ruleEString )
            {
            // InternalPDL.g:491:4: ( ruleEString )
            // InternalPDL.g:492:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getWorkSequenceRule());
            					}
            				

            					newCompositeNode(grammarAccess.getWorkSequenceAccess().getSuccessorWorkDefinitionCrossReference_7_0());
            				
            pushFollow(FOLLOW_17);
            ruleEString();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_8=(Token)match(input,25,FOLLOW_4); 

            			newLeafNode(otherlv_8, grammarAccess.getWorkSequenceAccess().getUsedressourceKeyword_8());
            		
            otherlv_9=(Token)match(input,12,FOLLOW_18); 

            			newLeafNode(otherlv_9, grammarAccess.getWorkSequenceAccess().getLeftCurlyBracketKeyword_9());
            		
            // InternalPDL.g:514:3: ( (lv_usedressource_10_0= ruleUsedRessource ) )
            // InternalPDL.g:515:4: (lv_usedressource_10_0= ruleUsedRessource )
            {
            // InternalPDL.g:515:4: (lv_usedressource_10_0= ruleUsedRessource )
            // InternalPDL.g:516:5: lv_usedressource_10_0= ruleUsedRessource
            {

            					newCompositeNode(grammarAccess.getWorkSequenceAccess().getUsedressourceUsedRessourceParserRuleCall_10_0());
            				
            pushFollow(FOLLOW_7);
            lv_usedressource_10_0=ruleUsedRessource();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getWorkSequenceRule());
            					}
            					add(
            						current,
            						"usedressource",
            						lv_usedressource_10_0,
            						"fr.n7.simplepdl.txt.PDL.UsedRessource");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalPDL.g:533:3: (otherlv_11= ',' ( (lv_usedressource_12_0= ruleUsedRessource ) ) )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==14) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalPDL.g:534:4: otherlv_11= ',' ( (lv_usedressource_12_0= ruleUsedRessource ) )
            	    {
            	    otherlv_11=(Token)match(input,14,FOLLOW_18); 

            	    				newLeafNode(otherlv_11, grammarAccess.getWorkSequenceAccess().getCommaKeyword_11_0());
            	    			
            	    // InternalPDL.g:538:4: ( (lv_usedressource_12_0= ruleUsedRessource ) )
            	    // InternalPDL.g:539:5: (lv_usedressource_12_0= ruleUsedRessource )
            	    {
            	    // InternalPDL.g:539:5: (lv_usedressource_12_0= ruleUsedRessource )
            	    // InternalPDL.g:540:6: lv_usedressource_12_0= ruleUsedRessource
            	    {

            	    						newCompositeNode(grammarAccess.getWorkSequenceAccess().getUsedressourceUsedRessourceParserRuleCall_11_1_0());
            	    					
            	    pushFollow(FOLLOW_7);
            	    lv_usedressource_12_0=ruleUsedRessource();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getWorkSequenceRule());
            	    						}
            	    						add(
            	    							current,
            	    							"usedressource",
            	    							lv_usedressource_12_0,
            	    							"fr.n7.simplepdl.txt.PDL.UsedRessource");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            otherlv_13=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_13, grammarAccess.getWorkSequenceAccess().getRightCurlyBracketKeyword_12());
            		
            otherlv_14=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_14, grammarAccess.getWorkSequenceAccess().getRightCurlyBracketKeyword_13());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleWorkSequence"


    // $ANTLR start "entryRuleGuidance"
    // InternalPDL.g:570:1: entryRuleGuidance returns [EObject current=null] : iv_ruleGuidance= ruleGuidance EOF ;
    public final EObject entryRuleGuidance() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleGuidance = null;


        try {
            // InternalPDL.g:570:49: (iv_ruleGuidance= ruleGuidance EOF )
            // InternalPDL.g:571:2: iv_ruleGuidance= ruleGuidance EOF
            {
             newCompositeNode(grammarAccess.getGuidanceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleGuidance=ruleGuidance();

            state._fsp--;

             current =iv_ruleGuidance; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleGuidance"


    // $ANTLR start "ruleGuidance"
    // InternalPDL.g:577:1: ruleGuidance returns [EObject current=null] : (otherlv_0= 'Guidance' otherlv_1= '{' otherlv_2= 'text' ( (lv_text_3_0= ruleEString ) ) (otherlv_4= 'element' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? otherlv_10= '}' ) ;
    public final EObject ruleGuidance() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        AntlrDatatypeRuleToken lv_text_3_0 = null;



        	enterRule();

        try {
            // InternalPDL.g:583:2: ( (otherlv_0= 'Guidance' otherlv_1= '{' otherlv_2= 'text' ( (lv_text_3_0= ruleEString ) ) (otherlv_4= 'element' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? otherlv_10= '}' ) )
            // InternalPDL.g:584:2: (otherlv_0= 'Guidance' otherlv_1= '{' otherlv_2= 'text' ( (lv_text_3_0= ruleEString ) ) (otherlv_4= 'element' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? otherlv_10= '}' )
            {
            // InternalPDL.g:584:2: (otherlv_0= 'Guidance' otherlv_1= '{' otherlv_2= 'text' ( (lv_text_3_0= ruleEString ) ) (otherlv_4= 'element' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? otherlv_10= '}' )
            // InternalPDL.g:585:3: otherlv_0= 'Guidance' otherlv_1= '{' otherlv_2= 'text' ( (lv_text_3_0= ruleEString ) ) (otherlv_4= 'element' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )? otherlv_10= '}'
            {
            otherlv_0=(Token)match(input,26,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getGuidanceAccess().getGuidanceKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_19); 

            			newLeafNode(otherlv_1, grammarAccess.getGuidanceAccess().getLeftCurlyBracketKeyword_1());
            		
            otherlv_2=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_2, grammarAccess.getGuidanceAccess().getTextKeyword_2());
            		
            // InternalPDL.g:597:3: ( (lv_text_3_0= ruleEString ) )
            // InternalPDL.g:598:4: (lv_text_3_0= ruleEString )
            {
            // InternalPDL.g:598:4: (lv_text_3_0= ruleEString )
            // InternalPDL.g:599:5: lv_text_3_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getGuidanceAccess().getTextEStringParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_20);
            lv_text_3_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getGuidanceRule());
            					}
            					set(
            						current,
            						"text",
            						lv_text_3_0,
            						"fr.n7.simplepdl.txt.PDL.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalPDL.g:616:3: (otherlv_4= 'element' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')' )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==28) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalPDL.g:617:4: otherlv_4= 'element' otherlv_5= '(' ( ( ruleEString ) ) (otherlv_7= ',' ( ( ruleEString ) ) )* otherlv_9= ')'
                    {
                    otherlv_4=(Token)match(input,28,FOLLOW_10); 

                    				newLeafNode(otherlv_4, grammarAccess.getGuidanceAccess().getElementKeyword_4_0());
                    			
                    otherlv_5=(Token)match(input,18,FOLLOW_3); 

                    				newLeafNode(otherlv_5, grammarAccess.getGuidanceAccess().getLeftParenthesisKeyword_4_1());
                    			
                    // InternalPDL.g:625:4: ( ( ruleEString ) )
                    // InternalPDL.g:626:5: ( ruleEString )
                    {
                    // InternalPDL.g:626:5: ( ruleEString )
                    // InternalPDL.g:627:6: ruleEString
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getGuidanceRule());
                    						}
                    					

                    						newCompositeNode(grammarAccess.getGuidanceAccess().getElementProcessElementCrossReference_4_2_0());
                    					
                    pushFollow(FOLLOW_11);
                    ruleEString();

                    state._fsp--;


                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalPDL.g:641:4: (otherlv_7= ',' ( ( ruleEString ) ) )*
                    loop10:
                    do {
                        int alt10=2;
                        int LA10_0 = input.LA(1);

                        if ( (LA10_0==14) ) {
                            alt10=1;
                        }


                        switch (alt10) {
                    	case 1 :
                    	    // InternalPDL.g:642:5: otherlv_7= ',' ( ( ruleEString ) )
                    	    {
                    	    otherlv_7=(Token)match(input,14,FOLLOW_3); 

                    	    					newLeafNode(otherlv_7, grammarAccess.getGuidanceAccess().getCommaKeyword_4_3_0());
                    	    				
                    	    // InternalPDL.g:646:5: ( ( ruleEString ) )
                    	    // InternalPDL.g:647:6: ( ruleEString )
                    	    {
                    	    // InternalPDL.g:647:6: ( ruleEString )
                    	    // InternalPDL.g:648:7: ruleEString
                    	    {

                    	    							if (current==null) {
                    	    								current = createModelElement(grammarAccess.getGuidanceRule());
                    	    							}
                    	    						

                    	    							newCompositeNode(grammarAccess.getGuidanceAccess().getElementProcessElementCrossReference_4_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_11);
                    	    ruleEString();

                    	    state._fsp--;


                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop10;
                        }
                    } while (true);

                    otherlv_9=(Token)match(input,19,FOLLOW_8); 

                    				newLeafNode(otherlv_9, grammarAccess.getGuidanceAccess().getRightParenthesisKeyword_4_4());
                    			

                    }
                    break;

            }

            otherlv_10=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getGuidanceAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleGuidance"


    // $ANTLR start "entryRuleUsedRessource"
    // InternalPDL.g:676:1: entryRuleUsedRessource returns [EObject current=null] : iv_ruleUsedRessource= ruleUsedRessource EOF ;
    public final EObject entryRuleUsedRessource() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUsedRessource = null;


        try {
            // InternalPDL.g:676:54: (iv_ruleUsedRessource= ruleUsedRessource EOF )
            // InternalPDL.g:677:2: iv_ruleUsedRessource= ruleUsedRessource EOF
            {
             newCompositeNode(grammarAccess.getUsedRessourceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleUsedRessource=ruleUsedRessource();

            state._fsp--;

             current =iv_ruleUsedRessource; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUsedRessource"


    // $ANTLR start "ruleUsedRessource"
    // InternalPDL.g:683:1: ruleUsedRessource returns [EObject current=null] : (otherlv_0= 'UsedRessource' otherlv_1= '{' (otherlv_2= 'usedQuantity' otherlv_3= '{' ( (lv_usedQuantity_4_0= ruleEInt ) ) (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )* otherlv_7= '}' )? otherlv_8= 'ressource' otherlv_9= '{' ( (lv_ressource_10_0= ruleRessource ) ) (otherlv_11= ',' ( (lv_ressource_12_0= ruleRessource ) ) )* otherlv_13= '}' otherlv_14= '}' ) ;
    public final EObject ruleUsedRessource() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        AntlrDatatypeRuleToken lv_usedQuantity_4_0 = null;

        AntlrDatatypeRuleToken lv_usedQuantity_6_0 = null;

        EObject lv_ressource_10_0 = null;

        EObject lv_ressource_12_0 = null;



        	enterRule();

        try {
            // InternalPDL.g:689:2: ( (otherlv_0= 'UsedRessource' otherlv_1= '{' (otherlv_2= 'usedQuantity' otherlv_3= '{' ( (lv_usedQuantity_4_0= ruleEInt ) ) (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )* otherlv_7= '}' )? otherlv_8= 'ressource' otherlv_9= '{' ( (lv_ressource_10_0= ruleRessource ) ) (otherlv_11= ',' ( (lv_ressource_12_0= ruleRessource ) ) )* otherlv_13= '}' otherlv_14= '}' ) )
            // InternalPDL.g:690:2: (otherlv_0= 'UsedRessource' otherlv_1= '{' (otherlv_2= 'usedQuantity' otherlv_3= '{' ( (lv_usedQuantity_4_0= ruleEInt ) ) (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )* otherlv_7= '}' )? otherlv_8= 'ressource' otherlv_9= '{' ( (lv_ressource_10_0= ruleRessource ) ) (otherlv_11= ',' ( (lv_ressource_12_0= ruleRessource ) ) )* otherlv_13= '}' otherlv_14= '}' )
            {
            // InternalPDL.g:690:2: (otherlv_0= 'UsedRessource' otherlv_1= '{' (otherlv_2= 'usedQuantity' otherlv_3= '{' ( (lv_usedQuantity_4_0= ruleEInt ) ) (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )* otherlv_7= '}' )? otherlv_8= 'ressource' otherlv_9= '{' ( (lv_ressource_10_0= ruleRessource ) ) (otherlv_11= ',' ( (lv_ressource_12_0= ruleRessource ) ) )* otherlv_13= '}' otherlv_14= '}' )
            // InternalPDL.g:691:3: otherlv_0= 'UsedRessource' otherlv_1= '{' (otherlv_2= 'usedQuantity' otherlv_3= '{' ( (lv_usedQuantity_4_0= ruleEInt ) ) (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )* otherlv_7= '}' )? otherlv_8= 'ressource' otherlv_9= '{' ( (lv_ressource_10_0= ruleRessource ) ) (otherlv_11= ',' ( (lv_ressource_12_0= ruleRessource ) ) )* otherlv_13= '}' otherlv_14= '}'
            {
            otherlv_0=(Token)match(input,29,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getUsedRessourceAccess().getUsedRessourceKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_21); 

            			newLeafNode(otherlv_1, grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalPDL.g:699:3: (otherlv_2= 'usedQuantity' otherlv_3= '{' ( (lv_usedQuantity_4_0= ruleEInt ) ) (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )* otherlv_7= '}' )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==30) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalPDL.g:700:4: otherlv_2= 'usedQuantity' otherlv_3= '{' ( (lv_usedQuantity_4_0= ruleEInt ) ) (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )* otherlv_7= '}'
                    {
                    otherlv_2=(Token)match(input,30,FOLLOW_4); 

                    				newLeafNode(otherlv_2, grammarAccess.getUsedRessourceAccess().getUsedQuantityKeyword_2_0());
                    			
                    otherlv_3=(Token)match(input,12,FOLLOW_22); 

                    				newLeafNode(otherlv_3, grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_2_1());
                    			
                    // InternalPDL.g:708:4: ( (lv_usedQuantity_4_0= ruleEInt ) )
                    // InternalPDL.g:709:5: (lv_usedQuantity_4_0= ruleEInt )
                    {
                    // InternalPDL.g:709:5: (lv_usedQuantity_4_0= ruleEInt )
                    // InternalPDL.g:710:6: lv_usedQuantity_4_0= ruleEInt
                    {

                    						newCompositeNode(grammarAccess.getUsedRessourceAccess().getUsedQuantityEIntParserRuleCall_2_2_0());
                    					
                    pushFollow(FOLLOW_7);
                    lv_usedQuantity_4_0=ruleEInt();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getUsedRessourceRule());
                    						}
                    						add(
                    							current,
                    							"usedQuantity",
                    							lv_usedQuantity_4_0,
                    							"fr.n7.simplepdl.txt.PDL.EInt");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalPDL.g:727:4: (otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) ) )*
                    loop12:
                    do {
                        int alt12=2;
                        int LA12_0 = input.LA(1);

                        if ( (LA12_0==14) ) {
                            alt12=1;
                        }


                        switch (alt12) {
                    	case 1 :
                    	    // InternalPDL.g:728:5: otherlv_5= ',' ( (lv_usedQuantity_6_0= ruleEInt ) )
                    	    {
                    	    otherlv_5=(Token)match(input,14,FOLLOW_22); 

                    	    					newLeafNode(otherlv_5, grammarAccess.getUsedRessourceAccess().getCommaKeyword_2_3_0());
                    	    				
                    	    // InternalPDL.g:732:5: ( (lv_usedQuantity_6_0= ruleEInt ) )
                    	    // InternalPDL.g:733:6: (lv_usedQuantity_6_0= ruleEInt )
                    	    {
                    	    // InternalPDL.g:733:6: (lv_usedQuantity_6_0= ruleEInt )
                    	    // InternalPDL.g:734:7: lv_usedQuantity_6_0= ruleEInt
                    	    {

                    	    							newCompositeNode(grammarAccess.getUsedRessourceAccess().getUsedQuantityEIntParserRuleCall_2_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_7);
                    	    lv_usedQuantity_6_0=ruleEInt();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getUsedRessourceRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"usedQuantity",
                    	    								lv_usedQuantity_6_0,
                    	    								"fr.n7.simplepdl.txt.PDL.EInt");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop12;
                        }
                    } while (true);

                    otherlv_7=(Token)match(input,15,FOLLOW_23); 

                    				newLeafNode(otherlv_7, grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_2_4());
                    			

                    }
                    break;

            }

            otherlv_8=(Token)match(input,31,FOLLOW_4); 

            			newLeafNode(otherlv_8, grammarAccess.getUsedRessourceAccess().getRessourceKeyword_3());
            		
            otherlv_9=(Token)match(input,12,FOLLOW_24); 

            			newLeafNode(otherlv_9, grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_4());
            		
            // InternalPDL.g:765:3: ( (lv_ressource_10_0= ruleRessource ) )
            // InternalPDL.g:766:4: (lv_ressource_10_0= ruleRessource )
            {
            // InternalPDL.g:766:4: (lv_ressource_10_0= ruleRessource )
            // InternalPDL.g:767:5: lv_ressource_10_0= ruleRessource
            {

            					newCompositeNode(grammarAccess.getUsedRessourceAccess().getRessourceRessourceParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_7);
            lv_ressource_10_0=ruleRessource();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getUsedRessourceRule());
            					}
            					add(
            						current,
            						"ressource",
            						lv_ressource_10_0,
            						"fr.n7.simplepdl.txt.PDL.Ressource");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalPDL.g:784:3: (otherlv_11= ',' ( (lv_ressource_12_0= ruleRessource ) ) )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==14) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalPDL.g:785:4: otherlv_11= ',' ( (lv_ressource_12_0= ruleRessource ) )
            	    {
            	    otherlv_11=(Token)match(input,14,FOLLOW_24); 

            	    				newLeafNode(otherlv_11, grammarAccess.getUsedRessourceAccess().getCommaKeyword_6_0());
            	    			
            	    // InternalPDL.g:789:4: ( (lv_ressource_12_0= ruleRessource ) )
            	    // InternalPDL.g:790:5: (lv_ressource_12_0= ruleRessource )
            	    {
            	    // InternalPDL.g:790:5: (lv_ressource_12_0= ruleRessource )
            	    // InternalPDL.g:791:6: lv_ressource_12_0= ruleRessource
            	    {

            	    						newCompositeNode(grammarAccess.getUsedRessourceAccess().getRessourceRessourceParserRuleCall_6_1_0());
            	    					
            	    pushFollow(FOLLOW_7);
            	    lv_ressource_12_0=ruleRessource();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getUsedRessourceRule());
            	    						}
            	    						add(
            	    							current,
            	    							"ressource",
            	    							lv_ressource_12_0,
            	    							"fr.n7.simplepdl.txt.PDL.Ressource");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);

            otherlv_13=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_13, grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_7());
            		
            otherlv_14=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_14, grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUsedRessource"


    // $ANTLR start "entryRuleEInt"
    // InternalPDL.g:821:1: entryRuleEInt returns [String current=null] : iv_ruleEInt= ruleEInt EOF ;
    public final String entryRuleEInt() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEInt = null;


        try {
            // InternalPDL.g:821:44: (iv_ruleEInt= ruleEInt EOF )
            // InternalPDL.g:822:2: iv_ruleEInt= ruleEInt EOF
            {
             newCompositeNode(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEInt=ruleEInt();

            state._fsp--;

             current =iv_ruleEInt.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalPDL.g:828:1: ruleEInt returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleEInt() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;


        	enterRule();

        try {
            // InternalPDL.g:834:2: ( ( (kw= '-' )? this_INT_1= RULE_INT ) )
            // InternalPDL.g:835:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            {
            // InternalPDL.g:835:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            // InternalPDL.g:836:3: (kw= '-' )? this_INT_1= RULE_INT
            {
            // InternalPDL.g:836:3: (kw= '-' )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==32) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalPDL.g:837:4: kw= '-'
                    {
                    kw=(Token)match(input,32,FOLLOW_25); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEIntAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEIntAccess().getINTTerminalRuleCall_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleRessource"
    // InternalPDL.g:854:1: entryRuleRessource returns [EObject current=null] : iv_ruleRessource= ruleRessource EOF ;
    public final EObject entryRuleRessource() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRessource = null;


        try {
            // InternalPDL.g:854:50: (iv_ruleRessource= ruleRessource EOF )
            // InternalPDL.g:855:2: iv_ruleRessource= ruleRessource EOF
            {
             newCompositeNode(grammarAccess.getRessourceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRessource=ruleRessource();

            state._fsp--;

             current =iv_ruleRessource; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRessource"


    // $ANTLR start "ruleRessource"
    // InternalPDL.g:861:1: ruleRessource returns [EObject current=null] : ( () otherlv_1= 'Ressource' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'quantity' otherlv_5= '{' ( (lv_quantity_6_0= ruleEInt ) ) (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )* otherlv_9= '}' )? otherlv_10= '}' ) ;
    public final EObject ruleRessource() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        AntlrDatatypeRuleToken lv_name_2_0 = null;

        AntlrDatatypeRuleToken lv_quantity_6_0 = null;

        AntlrDatatypeRuleToken lv_quantity_8_0 = null;



        	enterRule();

        try {
            // InternalPDL.g:867:2: ( ( () otherlv_1= 'Ressource' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'quantity' otherlv_5= '{' ( (lv_quantity_6_0= ruleEInt ) ) (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )* otherlv_9= '}' )? otherlv_10= '}' ) )
            // InternalPDL.g:868:2: ( () otherlv_1= 'Ressource' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'quantity' otherlv_5= '{' ( (lv_quantity_6_0= ruleEInt ) ) (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )* otherlv_9= '}' )? otherlv_10= '}' )
            {
            // InternalPDL.g:868:2: ( () otherlv_1= 'Ressource' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'quantity' otherlv_5= '{' ( (lv_quantity_6_0= ruleEInt ) ) (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )* otherlv_9= '}' )? otherlv_10= '}' )
            // InternalPDL.g:869:3: () otherlv_1= 'Ressource' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' (otherlv_4= 'quantity' otherlv_5= '{' ( (lv_quantity_6_0= ruleEInt ) ) (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )* otherlv_9= '}' )? otherlv_10= '}'
            {
            // InternalPDL.g:869:3: ()
            // InternalPDL.g:870:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getRessourceAccess().getRessourceAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,33,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getRessourceAccess().getRessourceKeyword_1());
            		
            // InternalPDL.g:880:3: ( (lv_name_2_0= ruleEString ) )
            // InternalPDL.g:881:4: (lv_name_2_0= ruleEString )
            {
            // InternalPDL.g:881:4: (lv_name_2_0= ruleEString )
            // InternalPDL.g:882:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getRessourceAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_4);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRessourceRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"fr.n7.simplepdl.txt.PDL.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_26); 

            			newLeafNode(otherlv_3, grammarAccess.getRessourceAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalPDL.g:903:3: (otherlv_4= 'quantity' otherlv_5= '{' ( (lv_quantity_6_0= ruleEInt ) ) (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )* otherlv_9= '}' )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==34) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalPDL.g:904:4: otherlv_4= 'quantity' otherlv_5= '{' ( (lv_quantity_6_0= ruleEInt ) ) (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )* otherlv_9= '}'
                    {
                    otherlv_4=(Token)match(input,34,FOLLOW_4); 

                    				newLeafNode(otherlv_4, grammarAccess.getRessourceAccess().getQuantityKeyword_4_0());
                    			
                    otherlv_5=(Token)match(input,12,FOLLOW_22); 

                    				newLeafNode(otherlv_5, grammarAccess.getRessourceAccess().getLeftCurlyBracketKeyword_4_1());
                    			
                    // InternalPDL.g:912:4: ( (lv_quantity_6_0= ruleEInt ) )
                    // InternalPDL.g:913:5: (lv_quantity_6_0= ruleEInt )
                    {
                    // InternalPDL.g:913:5: (lv_quantity_6_0= ruleEInt )
                    // InternalPDL.g:914:6: lv_quantity_6_0= ruleEInt
                    {

                    						newCompositeNode(grammarAccess.getRessourceAccess().getQuantityEIntParserRuleCall_4_2_0());
                    					
                    pushFollow(FOLLOW_7);
                    lv_quantity_6_0=ruleEInt();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getRessourceRule());
                    						}
                    						add(
                    							current,
                    							"quantity",
                    							lv_quantity_6_0,
                    							"fr.n7.simplepdl.txt.PDL.EInt");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalPDL.g:931:4: (otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) ) )*
                    loop16:
                    do {
                        int alt16=2;
                        int LA16_0 = input.LA(1);

                        if ( (LA16_0==14) ) {
                            alt16=1;
                        }


                        switch (alt16) {
                    	case 1 :
                    	    // InternalPDL.g:932:5: otherlv_7= ',' ( (lv_quantity_8_0= ruleEInt ) )
                    	    {
                    	    otherlv_7=(Token)match(input,14,FOLLOW_22); 

                    	    					newLeafNode(otherlv_7, grammarAccess.getRessourceAccess().getCommaKeyword_4_3_0());
                    	    				
                    	    // InternalPDL.g:936:5: ( (lv_quantity_8_0= ruleEInt ) )
                    	    // InternalPDL.g:937:6: (lv_quantity_8_0= ruleEInt )
                    	    {
                    	    // InternalPDL.g:937:6: (lv_quantity_8_0= ruleEInt )
                    	    // InternalPDL.g:938:7: lv_quantity_8_0= ruleEInt
                    	    {

                    	    							newCompositeNode(grammarAccess.getRessourceAccess().getQuantityEIntParserRuleCall_4_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_7);
                    	    lv_quantity_8_0=ruleEInt();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getRessourceRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"quantity",
                    	    								lv_quantity_8_0,
                    	    								"fr.n7.simplepdl.txt.PDL.EInt");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop16;
                        }
                    } while (true);

                    otherlv_9=(Token)match(input,15,FOLLOW_8); 

                    				newLeafNode(otherlv_9, grammarAccess.getRessourceAccess().getRightCurlyBracketKeyword_4_4());
                    			

                    }
                    break;

            }

            otherlv_10=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getRessourceAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRessource"


    // $ANTLR start "ruleWorkSequenceType"
    // InternalPDL.g:969:1: ruleWorkSequenceType returns [Enumerator current=null] : ( (enumLiteral_0= 'startToStart' ) | (enumLiteral_1= 'finishToStart' ) | (enumLiteral_2= 'startToFinish' ) | (enumLiteral_3= 'finishToFinish' ) ) ;
    public final Enumerator ruleWorkSequenceType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalPDL.g:975:2: ( ( (enumLiteral_0= 'startToStart' ) | (enumLiteral_1= 'finishToStart' ) | (enumLiteral_2= 'startToFinish' ) | (enumLiteral_3= 'finishToFinish' ) ) )
            // InternalPDL.g:976:2: ( (enumLiteral_0= 'startToStart' ) | (enumLiteral_1= 'finishToStart' ) | (enumLiteral_2= 'startToFinish' ) | (enumLiteral_3= 'finishToFinish' ) )
            {
            // InternalPDL.g:976:2: ( (enumLiteral_0= 'startToStart' ) | (enumLiteral_1= 'finishToStart' ) | (enumLiteral_2= 'startToFinish' ) | (enumLiteral_3= 'finishToFinish' ) )
            int alt18=4;
            switch ( input.LA(1) ) {
            case 35:
                {
                alt18=1;
                }
                break;
            case 36:
                {
                alt18=2;
                }
                break;
            case 37:
                {
                alt18=3;
                }
                break;
            case 38:
                {
                alt18=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }

            switch (alt18) {
                case 1 :
                    // InternalPDL.g:977:3: (enumLiteral_0= 'startToStart' )
                    {
                    // InternalPDL.g:977:3: (enumLiteral_0= 'startToStart' )
                    // InternalPDL.g:978:4: enumLiteral_0= 'startToStart'
                    {
                    enumLiteral_0=(Token)match(input,35,FOLLOW_2); 

                    				current = grammarAccess.getWorkSequenceTypeAccess().getStartToStartEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getWorkSequenceTypeAccess().getStartToStartEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalPDL.g:985:3: (enumLiteral_1= 'finishToStart' )
                    {
                    // InternalPDL.g:985:3: (enumLiteral_1= 'finishToStart' )
                    // InternalPDL.g:986:4: enumLiteral_1= 'finishToStart'
                    {
                    enumLiteral_1=(Token)match(input,36,FOLLOW_2); 

                    				current = grammarAccess.getWorkSequenceTypeAccess().getFinishToStartEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getWorkSequenceTypeAccess().getFinishToStartEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalPDL.g:993:3: (enumLiteral_2= 'startToFinish' )
                    {
                    // InternalPDL.g:993:3: (enumLiteral_2= 'startToFinish' )
                    // InternalPDL.g:994:4: enumLiteral_2= 'startToFinish'
                    {
                    enumLiteral_2=(Token)match(input,37,FOLLOW_2); 

                    				current = grammarAccess.getWorkSequenceTypeAccess().getStartToFinishEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getWorkSequenceTypeAccess().getStartToFinishEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalPDL.g:1001:3: (enumLiteral_3= 'finishToFinish' )
                    {
                    // InternalPDL.g:1001:3: (enumLiteral_3= 'finishToFinish' )
                    // InternalPDL.g:1002:4: enumLiteral_3= 'finishToFinish'
                    {
                    enumLiteral_3=(Token)match(input,38,FOLLOW_2); 

                    				current = grammarAccess.getWorkSequenceTypeAccess().getFinishToFinishEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getWorkSequenceTypeAccess().getFinishToFinishEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleWorkSequenceType"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x000000000000A000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000004210000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000128000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000084000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000108000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000007800000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000010008000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x00000000C0000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000100000040L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000400008000L});

}