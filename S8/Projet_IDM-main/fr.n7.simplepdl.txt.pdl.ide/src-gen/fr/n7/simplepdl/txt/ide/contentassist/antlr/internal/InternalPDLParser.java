package fr.n7.simplepdl.txt.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import fr.n7.simplepdl.txt.services.PDLGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalPDLParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'startToStart'", "'finishToStart'", "'startToFinish'", "'finishToFinish'", "'Process'", "'{'", "'}'", "'processElements'", "','", "'WorkDefinition'", "'linksToPredecessors'", "'('", "')'", "'linksToSuccessors'", "'WorkSequence'", "'linkType'", "'predecessor'", "'successor'", "'usedressource'", "'Guidance'", "'text'", "'element'", "'UsedRessource'", "'ressource'", "'usedQuantity'", "'-'", "'Ressource'", "'quantity'"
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

    	public void setGrammarAccess(PDLGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleProcess"
    // InternalPDL.g:53:1: entryRuleProcess : ruleProcess EOF ;
    public final void entryRuleProcess() throws RecognitionException {
        try {
            // InternalPDL.g:54:1: ( ruleProcess EOF )
            // InternalPDL.g:55:1: ruleProcess EOF
            {
             before(grammarAccess.getProcessRule()); 
            pushFollow(FOLLOW_1);
            ruleProcess();

            state._fsp--;

             after(grammarAccess.getProcessRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleProcess"


    // $ANTLR start "ruleProcess"
    // InternalPDL.g:62:1: ruleProcess : ( ( rule__Process__Group__0 ) ) ;
    public final void ruleProcess() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:66:2: ( ( ( rule__Process__Group__0 ) ) )
            // InternalPDL.g:67:2: ( ( rule__Process__Group__0 ) )
            {
            // InternalPDL.g:67:2: ( ( rule__Process__Group__0 ) )
            // InternalPDL.g:68:3: ( rule__Process__Group__0 )
            {
             before(grammarAccess.getProcessAccess().getGroup()); 
            // InternalPDL.g:69:3: ( rule__Process__Group__0 )
            // InternalPDL.g:69:4: rule__Process__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Process__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getProcessAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleProcess"


    // $ANTLR start "entryRuleProcessElement"
    // InternalPDL.g:78:1: entryRuleProcessElement : ruleProcessElement EOF ;
    public final void entryRuleProcessElement() throws RecognitionException {
        try {
            // InternalPDL.g:79:1: ( ruleProcessElement EOF )
            // InternalPDL.g:80:1: ruleProcessElement EOF
            {
             before(grammarAccess.getProcessElementRule()); 
            pushFollow(FOLLOW_1);
            ruleProcessElement();

            state._fsp--;

             after(grammarAccess.getProcessElementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleProcessElement"


    // $ANTLR start "ruleProcessElement"
    // InternalPDL.g:87:1: ruleProcessElement : ( ( rule__ProcessElement__Alternatives ) ) ;
    public final void ruleProcessElement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:91:2: ( ( ( rule__ProcessElement__Alternatives ) ) )
            // InternalPDL.g:92:2: ( ( rule__ProcessElement__Alternatives ) )
            {
            // InternalPDL.g:92:2: ( ( rule__ProcessElement__Alternatives ) )
            // InternalPDL.g:93:3: ( rule__ProcessElement__Alternatives )
            {
             before(grammarAccess.getProcessElementAccess().getAlternatives()); 
            // InternalPDL.g:94:3: ( rule__ProcessElement__Alternatives )
            // InternalPDL.g:94:4: rule__ProcessElement__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ProcessElement__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getProcessElementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleProcessElement"


    // $ANTLR start "entryRuleEString"
    // InternalPDL.g:103:1: entryRuleEString : ruleEString EOF ;
    public final void entryRuleEString() throws RecognitionException {
        try {
            // InternalPDL.g:104:1: ( ruleEString EOF )
            // InternalPDL.g:105:1: ruleEString EOF
            {
             before(grammarAccess.getEStringRule()); 
            pushFollow(FOLLOW_1);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getEStringRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEString"


    // $ANTLR start "ruleEString"
    // InternalPDL.g:112:1: ruleEString : ( ( rule__EString__Alternatives ) ) ;
    public final void ruleEString() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:116:2: ( ( ( rule__EString__Alternatives ) ) )
            // InternalPDL.g:117:2: ( ( rule__EString__Alternatives ) )
            {
            // InternalPDL.g:117:2: ( ( rule__EString__Alternatives ) )
            // InternalPDL.g:118:3: ( rule__EString__Alternatives )
            {
             before(grammarAccess.getEStringAccess().getAlternatives()); 
            // InternalPDL.g:119:3: ( rule__EString__Alternatives )
            // InternalPDL.g:119:4: rule__EString__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__EString__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getEStringAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleWorkDefinition"
    // InternalPDL.g:128:1: entryRuleWorkDefinition : ruleWorkDefinition EOF ;
    public final void entryRuleWorkDefinition() throws RecognitionException {
        try {
            // InternalPDL.g:129:1: ( ruleWorkDefinition EOF )
            // InternalPDL.g:130:1: ruleWorkDefinition EOF
            {
             before(grammarAccess.getWorkDefinitionRule()); 
            pushFollow(FOLLOW_1);
            ruleWorkDefinition();

            state._fsp--;

             after(grammarAccess.getWorkDefinitionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleWorkDefinition"


    // $ANTLR start "ruleWorkDefinition"
    // InternalPDL.g:137:1: ruleWorkDefinition : ( ( rule__WorkDefinition__Group__0 ) ) ;
    public final void ruleWorkDefinition() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:141:2: ( ( ( rule__WorkDefinition__Group__0 ) ) )
            // InternalPDL.g:142:2: ( ( rule__WorkDefinition__Group__0 ) )
            {
            // InternalPDL.g:142:2: ( ( rule__WorkDefinition__Group__0 ) )
            // InternalPDL.g:143:3: ( rule__WorkDefinition__Group__0 )
            {
             before(grammarAccess.getWorkDefinitionAccess().getGroup()); 
            // InternalPDL.g:144:3: ( rule__WorkDefinition__Group__0 )
            // InternalPDL.g:144:4: rule__WorkDefinition__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getWorkDefinitionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWorkDefinition"


    // $ANTLR start "entryRuleWorkSequence"
    // InternalPDL.g:153:1: entryRuleWorkSequence : ruleWorkSequence EOF ;
    public final void entryRuleWorkSequence() throws RecognitionException {
        try {
            // InternalPDL.g:154:1: ( ruleWorkSequence EOF )
            // InternalPDL.g:155:1: ruleWorkSequence EOF
            {
             before(grammarAccess.getWorkSequenceRule()); 
            pushFollow(FOLLOW_1);
            ruleWorkSequence();

            state._fsp--;

             after(grammarAccess.getWorkSequenceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleWorkSequence"


    // $ANTLR start "ruleWorkSequence"
    // InternalPDL.g:162:1: ruleWorkSequence : ( ( rule__WorkSequence__Group__0 ) ) ;
    public final void ruleWorkSequence() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:166:2: ( ( ( rule__WorkSequence__Group__0 ) ) )
            // InternalPDL.g:167:2: ( ( rule__WorkSequence__Group__0 ) )
            {
            // InternalPDL.g:167:2: ( ( rule__WorkSequence__Group__0 ) )
            // InternalPDL.g:168:3: ( rule__WorkSequence__Group__0 )
            {
             before(grammarAccess.getWorkSequenceAccess().getGroup()); 
            // InternalPDL.g:169:3: ( rule__WorkSequence__Group__0 )
            // InternalPDL.g:169:4: rule__WorkSequence__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getWorkSequenceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWorkSequence"


    // $ANTLR start "entryRuleGuidance"
    // InternalPDL.g:178:1: entryRuleGuidance : ruleGuidance EOF ;
    public final void entryRuleGuidance() throws RecognitionException {
        try {
            // InternalPDL.g:179:1: ( ruleGuidance EOF )
            // InternalPDL.g:180:1: ruleGuidance EOF
            {
             before(grammarAccess.getGuidanceRule()); 
            pushFollow(FOLLOW_1);
            ruleGuidance();

            state._fsp--;

             after(grammarAccess.getGuidanceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleGuidance"


    // $ANTLR start "ruleGuidance"
    // InternalPDL.g:187:1: ruleGuidance : ( ( rule__Guidance__Group__0 ) ) ;
    public final void ruleGuidance() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:191:2: ( ( ( rule__Guidance__Group__0 ) ) )
            // InternalPDL.g:192:2: ( ( rule__Guidance__Group__0 ) )
            {
            // InternalPDL.g:192:2: ( ( rule__Guidance__Group__0 ) )
            // InternalPDL.g:193:3: ( rule__Guidance__Group__0 )
            {
             before(grammarAccess.getGuidanceAccess().getGroup()); 
            // InternalPDL.g:194:3: ( rule__Guidance__Group__0 )
            // InternalPDL.g:194:4: rule__Guidance__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Guidance__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getGuidanceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleGuidance"


    // $ANTLR start "entryRuleUsedRessource"
    // InternalPDL.g:203:1: entryRuleUsedRessource : ruleUsedRessource EOF ;
    public final void entryRuleUsedRessource() throws RecognitionException {
        try {
            // InternalPDL.g:204:1: ( ruleUsedRessource EOF )
            // InternalPDL.g:205:1: ruleUsedRessource EOF
            {
             before(grammarAccess.getUsedRessourceRule()); 
            pushFollow(FOLLOW_1);
            ruleUsedRessource();

            state._fsp--;

             after(grammarAccess.getUsedRessourceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleUsedRessource"


    // $ANTLR start "ruleUsedRessource"
    // InternalPDL.g:212:1: ruleUsedRessource : ( ( rule__UsedRessource__Group__0 ) ) ;
    public final void ruleUsedRessource() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:216:2: ( ( ( rule__UsedRessource__Group__0 ) ) )
            // InternalPDL.g:217:2: ( ( rule__UsedRessource__Group__0 ) )
            {
            // InternalPDL.g:217:2: ( ( rule__UsedRessource__Group__0 ) )
            // InternalPDL.g:218:3: ( rule__UsedRessource__Group__0 )
            {
             before(grammarAccess.getUsedRessourceAccess().getGroup()); 
            // InternalPDL.g:219:3: ( rule__UsedRessource__Group__0 )
            // InternalPDL.g:219:4: rule__UsedRessource__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getUsedRessourceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleUsedRessource"


    // $ANTLR start "entryRuleEInt"
    // InternalPDL.g:228:1: entryRuleEInt : ruleEInt EOF ;
    public final void entryRuleEInt() throws RecognitionException {
        try {
            // InternalPDL.g:229:1: ( ruleEInt EOF )
            // InternalPDL.g:230:1: ruleEInt EOF
            {
             before(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getEIntRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalPDL.g:237:1: ruleEInt : ( ( rule__EInt__Group__0 ) ) ;
    public final void ruleEInt() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:241:2: ( ( ( rule__EInt__Group__0 ) ) )
            // InternalPDL.g:242:2: ( ( rule__EInt__Group__0 ) )
            {
            // InternalPDL.g:242:2: ( ( rule__EInt__Group__0 ) )
            // InternalPDL.g:243:3: ( rule__EInt__Group__0 )
            {
             before(grammarAccess.getEIntAccess().getGroup()); 
            // InternalPDL.g:244:3: ( rule__EInt__Group__0 )
            // InternalPDL.g:244:4: rule__EInt__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EInt__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEIntAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleRessource"
    // InternalPDL.g:253:1: entryRuleRessource : ruleRessource EOF ;
    public final void entryRuleRessource() throws RecognitionException {
        try {
            // InternalPDL.g:254:1: ( ruleRessource EOF )
            // InternalPDL.g:255:1: ruleRessource EOF
            {
             before(grammarAccess.getRessourceRule()); 
            pushFollow(FOLLOW_1);
            ruleRessource();

            state._fsp--;

             after(grammarAccess.getRessourceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRessource"


    // $ANTLR start "ruleRessource"
    // InternalPDL.g:262:1: ruleRessource : ( ( rule__Ressource__Group__0 ) ) ;
    public final void ruleRessource() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:266:2: ( ( ( rule__Ressource__Group__0 ) ) )
            // InternalPDL.g:267:2: ( ( rule__Ressource__Group__0 ) )
            {
            // InternalPDL.g:267:2: ( ( rule__Ressource__Group__0 ) )
            // InternalPDL.g:268:3: ( rule__Ressource__Group__0 )
            {
             before(grammarAccess.getRessourceAccess().getGroup()); 
            // InternalPDL.g:269:3: ( rule__Ressource__Group__0 )
            // InternalPDL.g:269:4: rule__Ressource__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Ressource__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRessourceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRessource"


    // $ANTLR start "ruleWorkSequenceType"
    // InternalPDL.g:278:1: ruleWorkSequenceType : ( ( rule__WorkSequenceType__Alternatives ) ) ;
    public final void ruleWorkSequenceType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:282:1: ( ( ( rule__WorkSequenceType__Alternatives ) ) )
            // InternalPDL.g:283:2: ( ( rule__WorkSequenceType__Alternatives ) )
            {
            // InternalPDL.g:283:2: ( ( rule__WorkSequenceType__Alternatives ) )
            // InternalPDL.g:284:3: ( rule__WorkSequenceType__Alternatives )
            {
             before(grammarAccess.getWorkSequenceTypeAccess().getAlternatives()); 
            // InternalPDL.g:285:3: ( rule__WorkSequenceType__Alternatives )
            // InternalPDL.g:285:4: rule__WorkSequenceType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequenceType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getWorkSequenceTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWorkSequenceType"


    // $ANTLR start "rule__ProcessElement__Alternatives"
    // InternalPDL.g:293:1: rule__ProcessElement__Alternatives : ( ( ruleWorkDefinition ) | ( ruleWorkSequence ) | ( ruleGuidance ) );
    public final void rule__ProcessElement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:297:1: ( ( ruleWorkDefinition ) | ( ruleWorkSequence ) | ( ruleGuidance ) )
            int alt1=3;
            switch ( input.LA(1) ) {
            case 20:
                {
                alt1=1;
                }
                break;
            case 25:
                {
                alt1=2;
                }
                break;
            case 30:
                {
                alt1=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalPDL.g:298:2: ( ruleWorkDefinition )
                    {
                    // InternalPDL.g:298:2: ( ruleWorkDefinition )
                    // InternalPDL.g:299:3: ruleWorkDefinition
                    {
                     before(grammarAccess.getProcessElementAccess().getWorkDefinitionParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleWorkDefinition();

                    state._fsp--;

                     after(grammarAccess.getProcessElementAccess().getWorkDefinitionParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalPDL.g:304:2: ( ruleWorkSequence )
                    {
                    // InternalPDL.g:304:2: ( ruleWorkSequence )
                    // InternalPDL.g:305:3: ruleWorkSequence
                    {
                     before(grammarAccess.getProcessElementAccess().getWorkSequenceParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleWorkSequence();

                    state._fsp--;

                     after(grammarAccess.getProcessElementAccess().getWorkSequenceParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalPDL.g:310:2: ( ruleGuidance )
                    {
                    // InternalPDL.g:310:2: ( ruleGuidance )
                    // InternalPDL.g:311:3: ruleGuidance
                    {
                     before(grammarAccess.getProcessElementAccess().getGuidanceParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleGuidance();

                    state._fsp--;

                     after(grammarAccess.getProcessElementAccess().getGuidanceParserRuleCall_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ProcessElement__Alternatives"


    // $ANTLR start "rule__EString__Alternatives"
    // InternalPDL.g:320:1: rule__EString__Alternatives : ( ( RULE_STRING ) | ( RULE_ID ) );
    public final void rule__EString__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:324:1: ( ( RULE_STRING ) | ( RULE_ID ) )
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==RULE_STRING) ) {
                alt2=1;
            }
            else if ( (LA2_0==RULE_ID) ) {
                alt2=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalPDL.g:325:2: ( RULE_STRING )
                    {
                    // InternalPDL.g:325:2: ( RULE_STRING )
                    // InternalPDL.g:326:3: RULE_STRING
                    {
                     before(grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0()); 
                    match(input,RULE_STRING,FOLLOW_2); 
                     after(grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalPDL.g:331:2: ( RULE_ID )
                    {
                    // InternalPDL.g:331:2: ( RULE_ID )
                    // InternalPDL.g:332:3: RULE_ID
                    {
                     before(grammarAccess.getEStringAccess().getIDTerminalRuleCall_1()); 
                    match(input,RULE_ID,FOLLOW_2); 
                     after(grammarAccess.getEStringAccess().getIDTerminalRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EString__Alternatives"


    // $ANTLR start "rule__WorkSequenceType__Alternatives"
    // InternalPDL.g:341:1: rule__WorkSequenceType__Alternatives : ( ( ( 'startToStart' ) ) | ( ( 'finishToStart' ) ) | ( ( 'startToFinish' ) ) | ( ( 'finishToFinish' ) ) );
    public final void rule__WorkSequenceType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:345:1: ( ( ( 'startToStart' ) ) | ( ( 'finishToStart' ) ) | ( ( 'startToFinish' ) ) | ( ( 'finishToFinish' ) ) )
            int alt3=4;
            switch ( input.LA(1) ) {
            case 11:
                {
                alt3=1;
                }
                break;
            case 12:
                {
                alt3=2;
                }
                break;
            case 13:
                {
                alt3=3;
                }
                break;
            case 14:
                {
                alt3=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalPDL.g:346:2: ( ( 'startToStart' ) )
                    {
                    // InternalPDL.g:346:2: ( ( 'startToStart' ) )
                    // InternalPDL.g:347:3: ( 'startToStart' )
                    {
                     before(grammarAccess.getWorkSequenceTypeAccess().getStartToStartEnumLiteralDeclaration_0()); 
                    // InternalPDL.g:348:3: ( 'startToStart' )
                    // InternalPDL.g:348:4: 'startToStart'
                    {
                    match(input,11,FOLLOW_2); 

                    }

                     after(grammarAccess.getWorkSequenceTypeAccess().getStartToStartEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalPDL.g:352:2: ( ( 'finishToStart' ) )
                    {
                    // InternalPDL.g:352:2: ( ( 'finishToStart' ) )
                    // InternalPDL.g:353:3: ( 'finishToStart' )
                    {
                     before(grammarAccess.getWorkSequenceTypeAccess().getFinishToStartEnumLiteralDeclaration_1()); 
                    // InternalPDL.g:354:3: ( 'finishToStart' )
                    // InternalPDL.g:354:4: 'finishToStart'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getWorkSequenceTypeAccess().getFinishToStartEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalPDL.g:358:2: ( ( 'startToFinish' ) )
                    {
                    // InternalPDL.g:358:2: ( ( 'startToFinish' ) )
                    // InternalPDL.g:359:3: ( 'startToFinish' )
                    {
                     before(grammarAccess.getWorkSequenceTypeAccess().getStartToFinishEnumLiteralDeclaration_2()); 
                    // InternalPDL.g:360:3: ( 'startToFinish' )
                    // InternalPDL.g:360:4: 'startToFinish'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getWorkSequenceTypeAccess().getStartToFinishEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalPDL.g:364:2: ( ( 'finishToFinish' ) )
                    {
                    // InternalPDL.g:364:2: ( ( 'finishToFinish' ) )
                    // InternalPDL.g:365:3: ( 'finishToFinish' )
                    {
                     before(grammarAccess.getWorkSequenceTypeAccess().getFinishToFinishEnumLiteralDeclaration_3()); 
                    // InternalPDL.g:366:3: ( 'finishToFinish' )
                    // InternalPDL.g:366:4: 'finishToFinish'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getWorkSequenceTypeAccess().getFinishToFinishEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequenceType__Alternatives"


    // $ANTLR start "rule__Process__Group__0"
    // InternalPDL.g:374:1: rule__Process__Group__0 : rule__Process__Group__0__Impl rule__Process__Group__1 ;
    public final void rule__Process__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:378:1: ( rule__Process__Group__0__Impl rule__Process__Group__1 )
            // InternalPDL.g:379:2: rule__Process__Group__0__Impl rule__Process__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Process__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__0"


    // $ANTLR start "rule__Process__Group__0__Impl"
    // InternalPDL.g:386:1: rule__Process__Group__0__Impl : ( () ) ;
    public final void rule__Process__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:390:1: ( ( () ) )
            // InternalPDL.g:391:1: ( () )
            {
            // InternalPDL.g:391:1: ( () )
            // InternalPDL.g:392:2: ()
            {
             before(grammarAccess.getProcessAccess().getProcessAction_0()); 
            // InternalPDL.g:393:2: ()
            // InternalPDL.g:393:3: 
            {
            }

             after(grammarAccess.getProcessAccess().getProcessAction_0()); 

            }


            }

        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__0__Impl"


    // $ANTLR start "rule__Process__Group__1"
    // InternalPDL.g:401:1: rule__Process__Group__1 : rule__Process__Group__1__Impl rule__Process__Group__2 ;
    public final void rule__Process__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:405:1: ( rule__Process__Group__1__Impl rule__Process__Group__2 )
            // InternalPDL.g:406:2: rule__Process__Group__1__Impl rule__Process__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Process__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__1"


    // $ANTLR start "rule__Process__Group__1__Impl"
    // InternalPDL.g:413:1: rule__Process__Group__1__Impl : ( 'Process' ) ;
    public final void rule__Process__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:417:1: ( ( 'Process' ) )
            // InternalPDL.g:418:1: ( 'Process' )
            {
            // InternalPDL.g:418:1: ( 'Process' )
            // InternalPDL.g:419:2: 'Process'
            {
             before(grammarAccess.getProcessAccess().getProcessKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getProcessAccess().getProcessKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__1__Impl"


    // $ANTLR start "rule__Process__Group__2"
    // InternalPDL.g:428:1: rule__Process__Group__2 : rule__Process__Group__2__Impl rule__Process__Group__3 ;
    public final void rule__Process__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:432:1: ( rule__Process__Group__2__Impl rule__Process__Group__3 )
            // InternalPDL.g:433:2: rule__Process__Group__2__Impl rule__Process__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Process__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__2"


    // $ANTLR start "rule__Process__Group__2__Impl"
    // InternalPDL.g:440:1: rule__Process__Group__2__Impl : ( ( rule__Process__NameAssignment_2 ) ) ;
    public final void rule__Process__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:444:1: ( ( ( rule__Process__NameAssignment_2 ) ) )
            // InternalPDL.g:445:1: ( ( rule__Process__NameAssignment_2 ) )
            {
            // InternalPDL.g:445:1: ( ( rule__Process__NameAssignment_2 ) )
            // InternalPDL.g:446:2: ( rule__Process__NameAssignment_2 )
            {
             before(grammarAccess.getProcessAccess().getNameAssignment_2()); 
            // InternalPDL.g:447:2: ( rule__Process__NameAssignment_2 )
            // InternalPDL.g:447:3: rule__Process__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Process__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getProcessAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__2__Impl"


    // $ANTLR start "rule__Process__Group__3"
    // InternalPDL.g:455:1: rule__Process__Group__3 : rule__Process__Group__3__Impl rule__Process__Group__4 ;
    public final void rule__Process__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:459:1: ( rule__Process__Group__3__Impl rule__Process__Group__4 )
            // InternalPDL.g:460:2: rule__Process__Group__3__Impl rule__Process__Group__4
            {
            pushFollow(FOLLOW_6);
            rule__Process__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__3"


    // $ANTLR start "rule__Process__Group__3__Impl"
    // InternalPDL.g:467:1: rule__Process__Group__3__Impl : ( '{' ) ;
    public final void rule__Process__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:471:1: ( ( '{' ) )
            // InternalPDL.g:472:1: ( '{' )
            {
            // InternalPDL.g:472:1: ( '{' )
            // InternalPDL.g:473:2: '{'
            {
             before(grammarAccess.getProcessAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getProcessAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__3__Impl"


    // $ANTLR start "rule__Process__Group__4"
    // InternalPDL.g:482:1: rule__Process__Group__4 : rule__Process__Group__4__Impl rule__Process__Group__5 ;
    public final void rule__Process__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:486:1: ( rule__Process__Group__4__Impl rule__Process__Group__5 )
            // InternalPDL.g:487:2: rule__Process__Group__4__Impl rule__Process__Group__5
            {
            pushFollow(FOLLOW_6);
            rule__Process__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__4"


    // $ANTLR start "rule__Process__Group__4__Impl"
    // InternalPDL.g:494:1: rule__Process__Group__4__Impl : ( ( rule__Process__Group_4__0 )? ) ;
    public final void rule__Process__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:498:1: ( ( ( rule__Process__Group_4__0 )? ) )
            // InternalPDL.g:499:1: ( ( rule__Process__Group_4__0 )? )
            {
            // InternalPDL.g:499:1: ( ( rule__Process__Group_4__0 )? )
            // InternalPDL.g:500:2: ( rule__Process__Group_4__0 )?
            {
             before(grammarAccess.getProcessAccess().getGroup_4()); 
            // InternalPDL.g:501:2: ( rule__Process__Group_4__0 )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==18) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalPDL.g:501:3: rule__Process__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Process__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getProcessAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__4__Impl"


    // $ANTLR start "rule__Process__Group__5"
    // InternalPDL.g:509:1: rule__Process__Group__5 : rule__Process__Group__5__Impl ;
    public final void rule__Process__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:513:1: ( rule__Process__Group__5__Impl )
            // InternalPDL.g:514:2: rule__Process__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Process__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__5"


    // $ANTLR start "rule__Process__Group__5__Impl"
    // InternalPDL.g:520:1: rule__Process__Group__5__Impl : ( '}' ) ;
    public final void rule__Process__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:524:1: ( ( '}' ) )
            // InternalPDL.g:525:1: ( '}' )
            {
            // InternalPDL.g:525:1: ( '}' )
            // InternalPDL.g:526:2: '}'
            {
             before(grammarAccess.getProcessAccess().getRightCurlyBracketKeyword_5()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getProcessAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group__5__Impl"


    // $ANTLR start "rule__Process__Group_4__0"
    // InternalPDL.g:536:1: rule__Process__Group_4__0 : rule__Process__Group_4__0__Impl rule__Process__Group_4__1 ;
    public final void rule__Process__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:540:1: ( rule__Process__Group_4__0__Impl rule__Process__Group_4__1 )
            // InternalPDL.g:541:2: rule__Process__Group_4__0__Impl rule__Process__Group_4__1
            {
            pushFollow(FOLLOW_5);
            rule__Process__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__0"


    // $ANTLR start "rule__Process__Group_4__0__Impl"
    // InternalPDL.g:548:1: rule__Process__Group_4__0__Impl : ( 'processElements' ) ;
    public final void rule__Process__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:552:1: ( ( 'processElements' ) )
            // InternalPDL.g:553:1: ( 'processElements' )
            {
            // InternalPDL.g:553:1: ( 'processElements' )
            // InternalPDL.g:554:2: 'processElements'
            {
             before(grammarAccess.getProcessAccess().getProcessElementsKeyword_4_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getProcessAccess().getProcessElementsKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__0__Impl"


    // $ANTLR start "rule__Process__Group_4__1"
    // InternalPDL.g:563:1: rule__Process__Group_4__1 : rule__Process__Group_4__1__Impl rule__Process__Group_4__2 ;
    public final void rule__Process__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:567:1: ( rule__Process__Group_4__1__Impl rule__Process__Group_4__2 )
            // InternalPDL.g:568:2: rule__Process__Group_4__1__Impl rule__Process__Group_4__2
            {
            pushFollow(FOLLOW_7);
            rule__Process__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__1"


    // $ANTLR start "rule__Process__Group_4__1__Impl"
    // InternalPDL.g:575:1: rule__Process__Group_4__1__Impl : ( '{' ) ;
    public final void rule__Process__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:579:1: ( ( '{' ) )
            // InternalPDL.g:580:1: ( '{' )
            {
            // InternalPDL.g:580:1: ( '{' )
            // InternalPDL.g:581:2: '{'
            {
             before(grammarAccess.getProcessAccess().getLeftCurlyBracketKeyword_4_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getProcessAccess().getLeftCurlyBracketKeyword_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__1__Impl"


    // $ANTLR start "rule__Process__Group_4__2"
    // InternalPDL.g:590:1: rule__Process__Group_4__2 : rule__Process__Group_4__2__Impl rule__Process__Group_4__3 ;
    public final void rule__Process__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:594:1: ( rule__Process__Group_4__2__Impl rule__Process__Group_4__3 )
            // InternalPDL.g:595:2: rule__Process__Group_4__2__Impl rule__Process__Group_4__3
            {
            pushFollow(FOLLOW_8);
            rule__Process__Group_4__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group_4__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__2"


    // $ANTLR start "rule__Process__Group_4__2__Impl"
    // InternalPDL.g:602:1: rule__Process__Group_4__2__Impl : ( ( rule__Process__ProcessElementsAssignment_4_2 ) ) ;
    public final void rule__Process__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:606:1: ( ( ( rule__Process__ProcessElementsAssignment_4_2 ) ) )
            // InternalPDL.g:607:1: ( ( rule__Process__ProcessElementsAssignment_4_2 ) )
            {
            // InternalPDL.g:607:1: ( ( rule__Process__ProcessElementsAssignment_4_2 ) )
            // InternalPDL.g:608:2: ( rule__Process__ProcessElementsAssignment_4_2 )
            {
             before(grammarAccess.getProcessAccess().getProcessElementsAssignment_4_2()); 
            // InternalPDL.g:609:2: ( rule__Process__ProcessElementsAssignment_4_2 )
            // InternalPDL.g:609:3: rule__Process__ProcessElementsAssignment_4_2
            {
            pushFollow(FOLLOW_2);
            rule__Process__ProcessElementsAssignment_4_2();

            state._fsp--;


            }

             after(grammarAccess.getProcessAccess().getProcessElementsAssignment_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__2__Impl"


    // $ANTLR start "rule__Process__Group_4__3"
    // InternalPDL.g:617:1: rule__Process__Group_4__3 : rule__Process__Group_4__3__Impl rule__Process__Group_4__4 ;
    public final void rule__Process__Group_4__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:621:1: ( rule__Process__Group_4__3__Impl rule__Process__Group_4__4 )
            // InternalPDL.g:622:2: rule__Process__Group_4__3__Impl rule__Process__Group_4__4
            {
            pushFollow(FOLLOW_8);
            rule__Process__Group_4__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group_4__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__3"


    // $ANTLR start "rule__Process__Group_4__3__Impl"
    // InternalPDL.g:629:1: rule__Process__Group_4__3__Impl : ( ( rule__Process__Group_4_3__0 )* ) ;
    public final void rule__Process__Group_4__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:633:1: ( ( ( rule__Process__Group_4_3__0 )* ) )
            // InternalPDL.g:634:1: ( ( rule__Process__Group_4_3__0 )* )
            {
            // InternalPDL.g:634:1: ( ( rule__Process__Group_4_3__0 )* )
            // InternalPDL.g:635:2: ( rule__Process__Group_4_3__0 )*
            {
             before(grammarAccess.getProcessAccess().getGroup_4_3()); 
            // InternalPDL.g:636:2: ( rule__Process__Group_4_3__0 )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==19) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalPDL.g:636:3: rule__Process__Group_4_3__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__Process__Group_4_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

             after(grammarAccess.getProcessAccess().getGroup_4_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__3__Impl"


    // $ANTLR start "rule__Process__Group_4__4"
    // InternalPDL.g:644:1: rule__Process__Group_4__4 : rule__Process__Group_4__4__Impl ;
    public final void rule__Process__Group_4__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:648:1: ( rule__Process__Group_4__4__Impl )
            // InternalPDL.g:649:2: rule__Process__Group_4__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Process__Group_4__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__4"


    // $ANTLR start "rule__Process__Group_4__4__Impl"
    // InternalPDL.g:655:1: rule__Process__Group_4__4__Impl : ( '}' ) ;
    public final void rule__Process__Group_4__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:659:1: ( ( '}' ) )
            // InternalPDL.g:660:1: ( '}' )
            {
            // InternalPDL.g:660:1: ( '}' )
            // InternalPDL.g:661:2: '}'
            {
             before(grammarAccess.getProcessAccess().getRightCurlyBracketKeyword_4_4()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getProcessAccess().getRightCurlyBracketKeyword_4_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4__4__Impl"


    // $ANTLR start "rule__Process__Group_4_3__0"
    // InternalPDL.g:671:1: rule__Process__Group_4_3__0 : rule__Process__Group_4_3__0__Impl rule__Process__Group_4_3__1 ;
    public final void rule__Process__Group_4_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:675:1: ( rule__Process__Group_4_3__0__Impl rule__Process__Group_4_3__1 )
            // InternalPDL.g:676:2: rule__Process__Group_4_3__0__Impl rule__Process__Group_4_3__1
            {
            pushFollow(FOLLOW_7);
            rule__Process__Group_4_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Process__Group_4_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4_3__0"


    // $ANTLR start "rule__Process__Group_4_3__0__Impl"
    // InternalPDL.g:683:1: rule__Process__Group_4_3__0__Impl : ( ',' ) ;
    public final void rule__Process__Group_4_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:687:1: ( ( ',' ) )
            // InternalPDL.g:688:1: ( ',' )
            {
            // InternalPDL.g:688:1: ( ',' )
            // InternalPDL.g:689:2: ','
            {
             before(grammarAccess.getProcessAccess().getCommaKeyword_4_3_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getProcessAccess().getCommaKeyword_4_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4_3__0__Impl"


    // $ANTLR start "rule__Process__Group_4_3__1"
    // InternalPDL.g:698:1: rule__Process__Group_4_3__1 : rule__Process__Group_4_3__1__Impl ;
    public final void rule__Process__Group_4_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:702:1: ( rule__Process__Group_4_3__1__Impl )
            // InternalPDL.g:703:2: rule__Process__Group_4_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Process__Group_4_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4_3__1"


    // $ANTLR start "rule__Process__Group_4_3__1__Impl"
    // InternalPDL.g:709:1: rule__Process__Group_4_3__1__Impl : ( ( rule__Process__ProcessElementsAssignment_4_3_1 ) ) ;
    public final void rule__Process__Group_4_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:713:1: ( ( ( rule__Process__ProcessElementsAssignment_4_3_1 ) ) )
            // InternalPDL.g:714:1: ( ( rule__Process__ProcessElementsAssignment_4_3_1 ) )
            {
            // InternalPDL.g:714:1: ( ( rule__Process__ProcessElementsAssignment_4_3_1 ) )
            // InternalPDL.g:715:2: ( rule__Process__ProcessElementsAssignment_4_3_1 )
            {
             before(grammarAccess.getProcessAccess().getProcessElementsAssignment_4_3_1()); 
            // InternalPDL.g:716:2: ( rule__Process__ProcessElementsAssignment_4_3_1 )
            // InternalPDL.g:716:3: rule__Process__ProcessElementsAssignment_4_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Process__ProcessElementsAssignment_4_3_1();

            state._fsp--;


            }

             after(grammarAccess.getProcessAccess().getProcessElementsAssignment_4_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__Group_4_3__1__Impl"


    // $ANTLR start "rule__WorkDefinition__Group__0"
    // InternalPDL.g:725:1: rule__WorkDefinition__Group__0 : rule__WorkDefinition__Group__0__Impl rule__WorkDefinition__Group__1 ;
    public final void rule__WorkDefinition__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:729:1: ( rule__WorkDefinition__Group__0__Impl rule__WorkDefinition__Group__1 )
            // InternalPDL.g:730:2: rule__WorkDefinition__Group__0__Impl rule__WorkDefinition__Group__1
            {
            pushFollow(FOLLOW_10);
            rule__WorkDefinition__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__0"


    // $ANTLR start "rule__WorkDefinition__Group__0__Impl"
    // InternalPDL.g:737:1: rule__WorkDefinition__Group__0__Impl : ( () ) ;
    public final void rule__WorkDefinition__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:741:1: ( ( () ) )
            // InternalPDL.g:742:1: ( () )
            {
            // InternalPDL.g:742:1: ( () )
            // InternalPDL.g:743:2: ()
            {
             before(grammarAccess.getWorkDefinitionAccess().getWorkDefinitionAction_0()); 
            // InternalPDL.g:744:2: ()
            // InternalPDL.g:744:3: 
            {
            }

             after(grammarAccess.getWorkDefinitionAccess().getWorkDefinitionAction_0()); 

            }


            }

        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__0__Impl"


    // $ANTLR start "rule__WorkDefinition__Group__1"
    // InternalPDL.g:752:1: rule__WorkDefinition__Group__1 : rule__WorkDefinition__Group__1__Impl rule__WorkDefinition__Group__2 ;
    public final void rule__WorkDefinition__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:756:1: ( rule__WorkDefinition__Group__1__Impl rule__WorkDefinition__Group__2 )
            // InternalPDL.g:757:2: rule__WorkDefinition__Group__1__Impl rule__WorkDefinition__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__WorkDefinition__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__1"


    // $ANTLR start "rule__WorkDefinition__Group__1__Impl"
    // InternalPDL.g:764:1: rule__WorkDefinition__Group__1__Impl : ( 'WorkDefinition' ) ;
    public final void rule__WorkDefinition__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:768:1: ( ( 'WorkDefinition' ) )
            // InternalPDL.g:769:1: ( 'WorkDefinition' )
            {
            // InternalPDL.g:769:1: ( 'WorkDefinition' )
            // InternalPDL.g:770:2: 'WorkDefinition'
            {
             before(grammarAccess.getWorkDefinitionAccess().getWorkDefinitionKeyword_1()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getWorkDefinitionKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__1__Impl"


    // $ANTLR start "rule__WorkDefinition__Group__2"
    // InternalPDL.g:779:1: rule__WorkDefinition__Group__2 : rule__WorkDefinition__Group__2__Impl rule__WorkDefinition__Group__3 ;
    public final void rule__WorkDefinition__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:783:1: ( rule__WorkDefinition__Group__2__Impl rule__WorkDefinition__Group__3 )
            // InternalPDL.g:784:2: rule__WorkDefinition__Group__2__Impl rule__WorkDefinition__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__WorkDefinition__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__2"


    // $ANTLR start "rule__WorkDefinition__Group__2__Impl"
    // InternalPDL.g:791:1: rule__WorkDefinition__Group__2__Impl : ( ( rule__WorkDefinition__NameAssignment_2 ) ) ;
    public final void rule__WorkDefinition__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:795:1: ( ( ( rule__WorkDefinition__NameAssignment_2 ) ) )
            // InternalPDL.g:796:1: ( ( rule__WorkDefinition__NameAssignment_2 ) )
            {
            // InternalPDL.g:796:1: ( ( rule__WorkDefinition__NameAssignment_2 ) )
            // InternalPDL.g:797:2: ( rule__WorkDefinition__NameAssignment_2 )
            {
             before(grammarAccess.getWorkDefinitionAccess().getNameAssignment_2()); 
            // InternalPDL.g:798:2: ( rule__WorkDefinition__NameAssignment_2 )
            // InternalPDL.g:798:3: rule__WorkDefinition__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getWorkDefinitionAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__2__Impl"


    // $ANTLR start "rule__WorkDefinition__Group__3"
    // InternalPDL.g:806:1: rule__WorkDefinition__Group__3 : rule__WorkDefinition__Group__3__Impl rule__WorkDefinition__Group__4 ;
    public final void rule__WorkDefinition__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:810:1: ( rule__WorkDefinition__Group__3__Impl rule__WorkDefinition__Group__4 )
            // InternalPDL.g:811:2: rule__WorkDefinition__Group__3__Impl rule__WorkDefinition__Group__4
            {
            pushFollow(FOLLOW_11);
            rule__WorkDefinition__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__3"


    // $ANTLR start "rule__WorkDefinition__Group__3__Impl"
    // InternalPDL.g:818:1: rule__WorkDefinition__Group__3__Impl : ( '{' ) ;
    public final void rule__WorkDefinition__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:822:1: ( ( '{' ) )
            // InternalPDL.g:823:1: ( '{' )
            {
            // InternalPDL.g:823:1: ( '{' )
            // InternalPDL.g:824:2: '{'
            {
             before(grammarAccess.getWorkDefinitionAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__3__Impl"


    // $ANTLR start "rule__WorkDefinition__Group__4"
    // InternalPDL.g:833:1: rule__WorkDefinition__Group__4 : rule__WorkDefinition__Group__4__Impl rule__WorkDefinition__Group__5 ;
    public final void rule__WorkDefinition__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:837:1: ( rule__WorkDefinition__Group__4__Impl rule__WorkDefinition__Group__5 )
            // InternalPDL.g:838:2: rule__WorkDefinition__Group__4__Impl rule__WorkDefinition__Group__5
            {
            pushFollow(FOLLOW_11);
            rule__WorkDefinition__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__4"


    // $ANTLR start "rule__WorkDefinition__Group__4__Impl"
    // InternalPDL.g:845:1: rule__WorkDefinition__Group__4__Impl : ( ( rule__WorkDefinition__Group_4__0 )? ) ;
    public final void rule__WorkDefinition__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:849:1: ( ( ( rule__WorkDefinition__Group_4__0 )? ) )
            // InternalPDL.g:850:1: ( ( rule__WorkDefinition__Group_4__0 )? )
            {
            // InternalPDL.g:850:1: ( ( rule__WorkDefinition__Group_4__0 )? )
            // InternalPDL.g:851:2: ( rule__WorkDefinition__Group_4__0 )?
            {
             before(grammarAccess.getWorkDefinitionAccess().getGroup_4()); 
            // InternalPDL.g:852:2: ( rule__WorkDefinition__Group_4__0 )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==21) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalPDL.g:852:3: rule__WorkDefinition__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__WorkDefinition__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getWorkDefinitionAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__4__Impl"


    // $ANTLR start "rule__WorkDefinition__Group__5"
    // InternalPDL.g:860:1: rule__WorkDefinition__Group__5 : rule__WorkDefinition__Group__5__Impl rule__WorkDefinition__Group__6 ;
    public final void rule__WorkDefinition__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:864:1: ( rule__WorkDefinition__Group__5__Impl rule__WorkDefinition__Group__6 )
            // InternalPDL.g:865:2: rule__WorkDefinition__Group__5__Impl rule__WorkDefinition__Group__6
            {
            pushFollow(FOLLOW_11);
            rule__WorkDefinition__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__5"


    // $ANTLR start "rule__WorkDefinition__Group__5__Impl"
    // InternalPDL.g:872:1: rule__WorkDefinition__Group__5__Impl : ( ( rule__WorkDefinition__Group_5__0 )? ) ;
    public final void rule__WorkDefinition__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:876:1: ( ( ( rule__WorkDefinition__Group_5__0 )? ) )
            // InternalPDL.g:877:1: ( ( rule__WorkDefinition__Group_5__0 )? )
            {
            // InternalPDL.g:877:1: ( ( rule__WorkDefinition__Group_5__0 )? )
            // InternalPDL.g:878:2: ( rule__WorkDefinition__Group_5__0 )?
            {
             before(grammarAccess.getWorkDefinitionAccess().getGroup_5()); 
            // InternalPDL.g:879:2: ( rule__WorkDefinition__Group_5__0 )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==24) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalPDL.g:879:3: rule__WorkDefinition__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__WorkDefinition__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getWorkDefinitionAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__5__Impl"


    // $ANTLR start "rule__WorkDefinition__Group__6"
    // InternalPDL.g:887:1: rule__WorkDefinition__Group__6 : rule__WorkDefinition__Group__6__Impl ;
    public final void rule__WorkDefinition__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:891:1: ( rule__WorkDefinition__Group__6__Impl )
            // InternalPDL.g:892:2: rule__WorkDefinition__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__6"


    // $ANTLR start "rule__WorkDefinition__Group__6__Impl"
    // InternalPDL.g:898:1: rule__WorkDefinition__Group__6__Impl : ( '}' ) ;
    public final void rule__WorkDefinition__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:902:1: ( ( '}' ) )
            // InternalPDL.g:903:1: ( '}' )
            {
            // InternalPDL.g:903:1: ( '}' )
            // InternalPDL.g:904:2: '}'
            {
             before(grammarAccess.getWorkDefinitionAccess().getRightCurlyBracketKeyword_6()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getRightCurlyBracketKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group__6__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_4__0"
    // InternalPDL.g:914:1: rule__WorkDefinition__Group_4__0 : rule__WorkDefinition__Group_4__0__Impl rule__WorkDefinition__Group_4__1 ;
    public final void rule__WorkDefinition__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:918:1: ( rule__WorkDefinition__Group_4__0__Impl rule__WorkDefinition__Group_4__1 )
            // InternalPDL.g:919:2: rule__WorkDefinition__Group_4__0__Impl rule__WorkDefinition__Group_4__1
            {
            pushFollow(FOLLOW_12);
            rule__WorkDefinition__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__0"


    // $ANTLR start "rule__WorkDefinition__Group_4__0__Impl"
    // InternalPDL.g:926:1: rule__WorkDefinition__Group_4__0__Impl : ( 'linksToPredecessors' ) ;
    public final void rule__WorkDefinition__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:930:1: ( ( 'linksToPredecessors' ) )
            // InternalPDL.g:931:1: ( 'linksToPredecessors' )
            {
            // InternalPDL.g:931:1: ( 'linksToPredecessors' )
            // InternalPDL.g:932:2: 'linksToPredecessors'
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsKeyword_4_0()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__0__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_4__1"
    // InternalPDL.g:941:1: rule__WorkDefinition__Group_4__1 : rule__WorkDefinition__Group_4__1__Impl rule__WorkDefinition__Group_4__2 ;
    public final void rule__WorkDefinition__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:945:1: ( rule__WorkDefinition__Group_4__1__Impl rule__WorkDefinition__Group_4__2 )
            // InternalPDL.g:946:2: rule__WorkDefinition__Group_4__1__Impl rule__WorkDefinition__Group_4__2
            {
            pushFollow(FOLLOW_4);
            rule__WorkDefinition__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__1"


    // $ANTLR start "rule__WorkDefinition__Group_4__1__Impl"
    // InternalPDL.g:953:1: rule__WorkDefinition__Group_4__1__Impl : ( '(' ) ;
    public final void rule__WorkDefinition__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:957:1: ( ( '(' ) )
            // InternalPDL.g:958:1: ( '(' )
            {
            // InternalPDL.g:958:1: ( '(' )
            // InternalPDL.g:959:2: '('
            {
             before(grammarAccess.getWorkDefinitionAccess().getLeftParenthesisKeyword_4_1()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getLeftParenthesisKeyword_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__1__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_4__2"
    // InternalPDL.g:968:1: rule__WorkDefinition__Group_4__2 : rule__WorkDefinition__Group_4__2__Impl rule__WorkDefinition__Group_4__3 ;
    public final void rule__WorkDefinition__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:972:1: ( rule__WorkDefinition__Group_4__2__Impl rule__WorkDefinition__Group_4__3 )
            // InternalPDL.g:973:2: rule__WorkDefinition__Group_4__2__Impl rule__WorkDefinition__Group_4__3
            {
            pushFollow(FOLLOW_13);
            rule__WorkDefinition__Group_4__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_4__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__2"


    // $ANTLR start "rule__WorkDefinition__Group_4__2__Impl"
    // InternalPDL.g:980:1: rule__WorkDefinition__Group_4__2__Impl : ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_2 ) ) ;
    public final void rule__WorkDefinition__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:984:1: ( ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_2 ) ) )
            // InternalPDL.g:985:1: ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_2 ) )
            {
            // InternalPDL.g:985:1: ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_2 ) )
            // InternalPDL.g:986:2: ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_2 )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsAssignment_4_2()); 
            // InternalPDL.g:987:2: ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_2 )
            // InternalPDL.g:987:3: rule__WorkDefinition__LinksToPredecessorsAssignment_4_2
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__LinksToPredecessorsAssignment_4_2();

            state._fsp--;


            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsAssignment_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__2__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_4__3"
    // InternalPDL.g:995:1: rule__WorkDefinition__Group_4__3 : rule__WorkDefinition__Group_4__3__Impl rule__WorkDefinition__Group_4__4 ;
    public final void rule__WorkDefinition__Group_4__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:999:1: ( rule__WorkDefinition__Group_4__3__Impl rule__WorkDefinition__Group_4__4 )
            // InternalPDL.g:1000:2: rule__WorkDefinition__Group_4__3__Impl rule__WorkDefinition__Group_4__4
            {
            pushFollow(FOLLOW_13);
            rule__WorkDefinition__Group_4__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_4__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__3"


    // $ANTLR start "rule__WorkDefinition__Group_4__3__Impl"
    // InternalPDL.g:1007:1: rule__WorkDefinition__Group_4__3__Impl : ( ( rule__WorkDefinition__Group_4_3__0 )* ) ;
    public final void rule__WorkDefinition__Group_4__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1011:1: ( ( ( rule__WorkDefinition__Group_4_3__0 )* ) )
            // InternalPDL.g:1012:1: ( ( rule__WorkDefinition__Group_4_3__0 )* )
            {
            // InternalPDL.g:1012:1: ( ( rule__WorkDefinition__Group_4_3__0 )* )
            // InternalPDL.g:1013:2: ( rule__WorkDefinition__Group_4_3__0 )*
            {
             before(grammarAccess.getWorkDefinitionAccess().getGroup_4_3()); 
            // InternalPDL.g:1014:2: ( rule__WorkDefinition__Group_4_3__0 )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==19) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalPDL.g:1014:3: rule__WorkDefinition__Group_4_3__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__WorkDefinition__Group_4_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

             after(grammarAccess.getWorkDefinitionAccess().getGroup_4_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__3__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_4__4"
    // InternalPDL.g:1022:1: rule__WorkDefinition__Group_4__4 : rule__WorkDefinition__Group_4__4__Impl ;
    public final void rule__WorkDefinition__Group_4__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1026:1: ( rule__WorkDefinition__Group_4__4__Impl )
            // InternalPDL.g:1027:2: rule__WorkDefinition__Group_4__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_4__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__4"


    // $ANTLR start "rule__WorkDefinition__Group_4__4__Impl"
    // InternalPDL.g:1033:1: rule__WorkDefinition__Group_4__4__Impl : ( ')' ) ;
    public final void rule__WorkDefinition__Group_4__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1037:1: ( ( ')' ) )
            // InternalPDL.g:1038:1: ( ')' )
            {
            // InternalPDL.g:1038:1: ( ')' )
            // InternalPDL.g:1039:2: ')'
            {
             before(grammarAccess.getWorkDefinitionAccess().getRightParenthesisKeyword_4_4()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getRightParenthesisKeyword_4_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4__4__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_4_3__0"
    // InternalPDL.g:1049:1: rule__WorkDefinition__Group_4_3__0 : rule__WorkDefinition__Group_4_3__0__Impl rule__WorkDefinition__Group_4_3__1 ;
    public final void rule__WorkDefinition__Group_4_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1053:1: ( rule__WorkDefinition__Group_4_3__0__Impl rule__WorkDefinition__Group_4_3__1 )
            // InternalPDL.g:1054:2: rule__WorkDefinition__Group_4_3__0__Impl rule__WorkDefinition__Group_4_3__1
            {
            pushFollow(FOLLOW_4);
            rule__WorkDefinition__Group_4_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_4_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4_3__0"


    // $ANTLR start "rule__WorkDefinition__Group_4_3__0__Impl"
    // InternalPDL.g:1061:1: rule__WorkDefinition__Group_4_3__0__Impl : ( ',' ) ;
    public final void rule__WorkDefinition__Group_4_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1065:1: ( ( ',' ) )
            // InternalPDL.g:1066:1: ( ',' )
            {
            // InternalPDL.g:1066:1: ( ',' )
            // InternalPDL.g:1067:2: ','
            {
             before(grammarAccess.getWorkDefinitionAccess().getCommaKeyword_4_3_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getCommaKeyword_4_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4_3__0__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_4_3__1"
    // InternalPDL.g:1076:1: rule__WorkDefinition__Group_4_3__1 : rule__WorkDefinition__Group_4_3__1__Impl ;
    public final void rule__WorkDefinition__Group_4_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1080:1: ( rule__WorkDefinition__Group_4_3__1__Impl )
            // InternalPDL.g:1081:2: rule__WorkDefinition__Group_4_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_4_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4_3__1"


    // $ANTLR start "rule__WorkDefinition__Group_4_3__1__Impl"
    // InternalPDL.g:1087:1: rule__WorkDefinition__Group_4_3__1__Impl : ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1 ) ) ;
    public final void rule__WorkDefinition__Group_4_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1091:1: ( ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1 ) ) )
            // InternalPDL.g:1092:1: ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1 ) )
            {
            // InternalPDL.g:1092:1: ( ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1 ) )
            // InternalPDL.g:1093:2: ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1 )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsAssignment_4_3_1()); 
            // InternalPDL.g:1094:2: ( rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1 )
            // InternalPDL.g:1094:3: rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1();

            state._fsp--;


            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsAssignment_4_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_4_3__1__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_5__0"
    // InternalPDL.g:1103:1: rule__WorkDefinition__Group_5__0 : rule__WorkDefinition__Group_5__0__Impl rule__WorkDefinition__Group_5__1 ;
    public final void rule__WorkDefinition__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1107:1: ( rule__WorkDefinition__Group_5__0__Impl rule__WorkDefinition__Group_5__1 )
            // InternalPDL.g:1108:2: rule__WorkDefinition__Group_5__0__Impl rule__WorkDefinition__Group_5__1
            {
            pushFollow(FOLLOW_12);
            rule__WorkDefinition__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__0"


    // $ANTLR start "rule__WorkDefinition__Group_5__0__Impl"
    // InternalPDL.g:1115:1: rule__WorkDefinition__Group_5__0__Impl : ( 'linksToSuccessors' ) ;
    public final void rule__WorkDefinition__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1119:1: ( ( 'linksToSuccessors' ) )
            // InternalPDL.g:1120:1: ( 'linksToSuccessors' )
            {
            // InternalPDL.g:1120:1: ( 'linksToSuccessors' )
            // InternalPDL.g:1121:2: 'linksToSuccessors'
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsKeyword_5_0()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__0__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_5__1"
    // InternalPDL.g:1130:1: rule__WorkDefinition__Group_5__1 : rule__WorkDefinition__Group_5__1__Impl rule__WorkDefinition__Group_5__2 ;
    public final void rule__WorkDefinition__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1134:1: ( rule__WorkDefinition__Group_5__1__Impl rule__WorkDefinition__Group_5__2 )
            // InternalPDL.g:1135:2: rule__WorkDefinition__Group_5__1__Impl rule__WorkDefinition__Group_5__2
            {
            pushFollow(FOLLOW_4);
            rule__WorkDefinition__Group_5__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_5__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__1"


    // $ANTLR start "rule__WorkDefinition__Group_5__1__Impl"
    // InternalPDL.g:1142:1: rule__WorkDefinition__Group_5__1__Impl : ( '(' ) ;
    public final void rule__WorkDefinition__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1146:1: ( ( '(' ) )
            // InternalPDL.g:1147:1: ( '(' )
            {
            // InternalPDL.g:1147:1: ( '(' )
            // InternalPDL.g:1148:2: '('
            {
             before(grammarAccess.getWorkDefinitionAccess().getLeftParenthesisKeyword_5_1()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getLeftParenthesisKeyword_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__1__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_5__2"
    // InternalPDL.g:1157:1: rule__WorkDefinition__Group_5__2 : rule__WorkDefinition__Group_5__2__Impl rule__WorkDefinition__Group_5__3 ;
    public final void rule__WorkDefinition__Group_5__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1161:1: ( rule__WorkDefinition__Group_5__2__Impl rule__WorkDefinition__Group_5__3 )
            // InternalPDL.g:1162:2: rule__WorkDefinition__Group_5__2__Impl rule__WorkDefinition__Group_5__3
            {
            pushFollow(FOLLOW_13);
            rule__WorkDefinition__Group_5__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_5__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__2"


    // $ANTLR start "rule__WorkDefinition__Group_5__2__Impl"
    // InternalPDL.g:1169:1: rule__WorkDefinition__Group_5__2__Impl : ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_2 ) ) ;
    public final void rule__WorkDefinition__Group_5__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1173:1: ( ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_2 ) ) )
            // InternalPDL.g:1174:1: ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_2 ) )
            {
            // InternalPDL.g:1174:1: ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_2 ) )
            // InternalPDL.g:1175:2: ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_2 )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsAssignment_5_2()); 
            // InternalPDL.g:1176:2: ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_2 )
            // InternalPDL.g:1176:3: rule__WorkDefinition__LinksToSuccessorsAssignment_5_2
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__LinksToSuccessorsAssignment_5_2();

            state._fsp--;


            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsAssignment_5_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__2__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_5__3"
    // InternalPDL.g:1184:1: rule__WorkDefinition__Group_5__3 : rule__WorkDefinition__Group_5__3__Impl rule__WorkDefinition__Group_5__4 ;
    public final void rule__WorkDefinition__Group_5__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1188:1: ( rule__WorkDefinition__Group_5__3__Impl rule__WorkDefinition__Group_5__4 )
            // InternalPDL.g:1189:2: rule__WorkDefinition__Group_5__3__Impl rule__WorkDefinition__Group_5__4
            {
            pushFollow(FOLLOW_13);
            rule__WorkDefinition__Group_5__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_5__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__3"


    // $ANTLR start "rule__WorkDefinition__Group_5__3__Impl"
    // InternalPDL.g:1196:1: rule__WorkDefinition__Group_5__3__Impl : ( ( rule__WorkDefinition__Group_5_3__0 )* ) ;
    public final void rule__WorkDefinition__Group_5__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1200:1: ( ( ( rule__WorkDefinition__Group_5_3__0 )* ) )
            // InternalPDL.g:1201:1: ( ( rule__WorkDefinition__Group_5_3__0 )* )
            {
            // InternalPDL.g:1201:1: ( ( rule__WorkDefinition__Group_5_3__0 )* )
            // InternalPDL.g:1202:2: ( rule__WorkDefinition__Group_5_3__0 )*
            {
             before(grammarAccess.getWorkDefinitionAccess().getGroup_5_3()); 
            // InternalPDL.g:1203:2: ( rule__WorkDefinition__Group_5_3__0 )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==19) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalPDL.g:1203:3: rule__WorkDefinition__Group_5_3__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__WorkDefinition__Group_5_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

             after(grammarAccess.getWorkDefinitionAccess().getGroup_5_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__3__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_5__4"
    // InternalPDL.g:1211:1: rule__WorkDefinition__Group_5__4 : rule__WorkDefinition__Group_5__4__Impl ;
    public final void rule__WorkDefinition__Group_5__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1215:1: ( rule__WorkDefinition__Group_5__4__Impl )
            // InternalPDL.g:1216:2: rule__WorkDefinition__Group_5__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_5__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__4"


    // $ANTLR start "rule__WorkDefinition__Group_5__4__Impl"
    // InternalPDL.g:1222:1: rule__WorkDefinition__Group_5__4__Impl : ( ')' ) ;
    public final void rule__WorkDefinition__Group_5__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1226:1: ( ( ')' ) )
            // InternalPDL.g:1227:1: ( ')' )
            {
            // InternalPDL.g:1227:1: ( ')' )
            // InternalPDL.g:1228:2: ')'
            {
             before(grammarAccess.getWorkDefinitionAccess().getRightParenthesisKeyword_5_4()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getRightParenthesisKeyword_5_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5__4__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_5_3__0"
    // InternalPDL.g:1238:1: rule__WorkDefinition__Group_5_3__0 : rule__WorkDefinition__Group_5_3__0__Impl rule__WorkDefinition__Group_5_3__1 ;
    public final void rule__WorkDefinition__Group_5_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1242:1: ( rule__WorkDefinition__Group_5_3__0__Impl rule__WorkDefinition__Group_5_3__1 )
            // InternalPDL.g:1243:2: rule__WorkDefinition__Group_5_3__0__Impl rule__WorkDefinition__Group_5_3__1
            {
            pushFollow(FOLLOW_4);
            rule__WorkDefinition__Group_5_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_5_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5_3__0"


    // $ANTLR start "rule__WorkDefinition__Group_5_3__0__Impl"
    // InternalPDL.g:1250:1: rule__WorkDefinition__Group_5_3__0__Impl : ( ',' ) ;
    public final void rule__WorkDefinition__Group_5_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1254:1: ( ( ',' ) )
            // InternalPDL.g:1255:1: ( ',' )
            {
            // InternalPDL.g:1255:1: ( ',' )
            // InternalPDL.g:1256:2: ','
            {
             before(grammarAccess.getWorkDefinitionAccess().getCommaKeyword_5_3_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getWorkDefinitionAccess().getCommaKeyword_5_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5_3__0__Impl"


    // $ANTLR start "rule__WorkDefinition__Group_5_3__1"
    // InternalPDL.g:1265:1: rule__WorkDefinition__Group_5_3__1 : rule__WorkDefinition__Group_5_3__1__Impl ;
    public final void rule__WorkDefinition__Group_5_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1269:1: ( rule__WorkDefinition__Group_5_3__1__Impl )
            // InternalPDL.g:1270:2: rule__WorkDefinition__Group_5_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__Group_5_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5_3__1"


    // $ANTLR start "rule__WorkDefinition__Group_5_3__1__Impl"
    // InternalPDL.g:1276:1: rule__WorkDefinition__Group_5_3__1__Impl : ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1 ) ) ;
    public final void rule__WorkDefinition__Group_5_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1280:1: ( ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1 ) ) )
            // InternalPDL.g:1281:1: ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1 ) )
            {
            // InternalPDL.g:1281:1: ( ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1 ) )
            // InternalPDL.g:1282:2: ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1 )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsAssignment_5_3_1()); 
            // InternalPDL.g:1283:2: ( rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1 )
            // InternalPDL.g:1283:3: rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1
            {
            pushFollow(FOLLOW_2);
            rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1();

            state._fsp--;


            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsAssignment_5_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__Group_5_3__1__Impl"


    // $ANTLR start "rule__WorkSequence__Group__0"
    // InternalPDL.g:1292:1: rule__WorkSequence__Group__0 : rule__WorkSequence__Group__0__Impl rule__WorkSequence__Group__1 ;
    public final void rule__WorkSequence__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1296:1: ( rule__WorkSequence__Group__0__Impl rule__WorkSequence__Group__1 )
            // InternalPDL.g:1297:2: rule__WorkSequence__Group__0__Impl rule__WorkSequence__Group__1
            {
            pushFollow(FOLLOW_5);
            rule__WorkSequence__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__0"


    // $ANTLR start "rule__WorkSequence__Group__0__Impl"
    // InternalPDL.g:1304:1: rule__WorkSequence__Group__0__Impl : ( 'WorkSequence' ) ;
    public final void rule__WorkSequence__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1308:1: ( ( 'WorkSequence' ) )
            // InternalPDL.g:1309:1: ( 'WorkSequence' )
            {
            // InternalPDL.g:1309:1: ( 'WorkSequence' )
            // InternalPDL.g:1310:2: 'WorkSequence'
            {
             before(grammarAccess.getWorkSequenceAccess().getWorkSequenceKeyword_0()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getWorkSequenceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__0__Impl"


    // $ANTLR start "rule__WorkSequence__Group__1"
    // InternalPDL.g:1319:1: rule__WorkSequence__Group__1 : rule__WorkSequence__Group__1__Impl rule__WorkSequence__Group__2 ;
    public final void rule__WorkSequence__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1323:1: ( rule__WorkSequence__Group__1__Impl rule__WorkSequence__Group__2 )
            // InternalPDL.g:1324:2: rule__WorkSequence__Group__1__Impl rule__WorkSequence__Group__2
            {
            pushFollow(FOLLOW_14);
            rule__WorkSequence__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__1"


    // $ANTLR start "rule__WorkSequence__Group__1__Impl"
    // InternalPDL.g:1331:1: rule__WorkSequence__Group__1__Impl : ( '{' ) ;
    public final void rule__WorkSequence__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1335:1: ( ( '{' ) )
            // InternalPDL.g:1336:1: ( '{' )
            {
            // InternalPDL.g:1336:1: ( '{' )
            // InternalPDL.g:1337:2: '{'
            {
             before(grammarAccess.getWorkSequenceAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__1__Impl"


    // $ANTLR start "rule__WorkSequence__Group__2"
    // InternalPDL.g:1346:1: rule__WorkSequence__Group__2 : rule__WorkSequence__Group__2__Impl rule__WorkSequence__Group__3 ;
    public final void rule__WorkSequence__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1350:1: ( rule__WorkSequence__Group__2__Impl rule__WorkSequence__Group__3 )
            // InternalPDL.g:1351:2: rule__WorkSequence__Group__2__Impl rule__WorkSequence__Group__3
            {
            pushFollow(FOLLOW_15);
            rule__WorkSequence__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__2"


    // $ANTLR start "rule__WorkSequence__Group__2__Impl"
    // InternalPDL.g:1358:1: rule__WorkSequence__Group__2__Impl : ( 'linkType' ) ;
    public final void rule__WorkSequence__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1362:1: ( ( 'linkType' ) )
            // InternalPDL.g:1363:1: ( 'linkType' )
            {
            // InternalPDL.g:1363:1: ( 'linkType' )
            // InternalPDL.g:1364:2: 'linkType'
            {
             before(grammarAccess.getWorkSequenceAccess().getLinkTypeKeyword_2()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getLinkTypeKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__2__Impl"


    // $ANTLR start "rule__WorkSequence__Group__3"
    // InternalPDL.g:1373:1: rule__WorkSequence__Group__3 : rule__WorkSequence__Group__3__Impl rule__WorkSequence__Group__4 ;
    public final void rule__WorkSequence__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1377:1: ( rule__WorkSequence__Group__3__Impl rule__WorkSequence__Group__4 )
            // InternalPDL.g:1378:2: rule__WorkSequence__Group__3__Impl rule__WorkSequence__Group__4
            {
            pushFollow(FOLLOW_16);
            rule__WorkSequence__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__3"


    // $ANTLR start "rule__WorkSequence__Group__3__Impl"
    // InternalPDL.g:1385:1: rule__WorkSequence__Group__3__Impl : ( ( rule__WorkSequence__LinkTypeAssignment_3 ) ) ;
    public final void rule__WorkSequence__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1389:1: ( ( ( rule__WorkSequence__LinkTypeAssignment_3 ) ) )
            // InternalPDL.g:1390:1: ( ( rule__WorkSequence__LinkTypeAssignment_3 ) )
            {
            // InternalPDL.g:1390:1: ( ( rule__WorkSequence__LinkTypeAssignment_3 ) )
            // InternalPDL.g:1391:2: ( rule__WorkSequence__LinkTypeAssignment_3 )
            {
             before(grammarAccess.getWorkSequenceAccess().getLinkTypeAssignment_3()); 
            // InternalPDL.g:1392:2: ( rule__WorkSequence__LinkTypeAssignment_3 )
            // InternalPDL.g:1392:3: rule__WorkSequence__LinkTypeAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__LinkTypeAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getWorkSequenceAccess().getLinkTypeAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__3__Impl"


    // $ANTLR start "rule__WorkSequence__Group__4"
    // InternalPDL.g:1400:1: rule__WorkSequence__Group__4 : rule__WorkSequence__Group__4__Impl rule__WorkSequence__Group__5 ;
    public final void rule__WorkSequence__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1404:1: ( rule__WorkSequence__Group__4__Impl rule__WorkSequence__Group__5 )
            // InternalPDL.g:1405:2: rule__WorkSequence__Group__4__Impl rule__WorkSequence__Group__5
            {
            pushFollow(FOLLOW_4);
            rule__WorkSequence__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__4"


    // $ANTLR start "rule__WorkSequence__Group__4__Impl"
    // InternalPDL.g:1412:1: rule__WorkSequence__Group__4__Impl : ( 'predecessor' ) ;
    public final void rule__WorkSequence__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1416:1: ( ( 'predecessor' ) )
            // InternalPDL.g:1417:1: ( 'predecessor' )
            {
            // InternalPDL.g:1417:1: ( 'predecessor' )
            // InternalPDL.g:1418:2: 'predecessor'
            {
             before(grammarAccess.getWorkSequenceAccess().getPredecessorKeyword_4()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getPredecessorKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__4__Impl"


    // $ANTLR start "rule__WorkSequence__Group__5"
    // InternalPDL.g:1427:1: rule__WorkSequence__Group__5 : rule__WorkSequence__Group__5__Impl rule__WorkSequence__Group__6 ;
    public final void rule__WorkSequence__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1431:1: ( rule__WorkSequence__Group__5__Impl rule__WorkSequence__Group__6 )
            // InternalPDL.g:1432:2: rule__WorkSequence__Group__5__Impl rule__WorkSequence__Group__6
            {
            pushFollow(FOLLOW_17);
            rule__WorkSequence__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__5"


    // $ANTLR start "rule__WorkSequence__Group__5__Impl"
    // InternalPDL.g:1439:1: rule__WorkSequence__Group__5__Impl : ( ( rule__WorkSequence__PredecessorAssignment_5 ) ) ;
    public final void rule__WorkSequence__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1443:1: ( ( ( rule__WorkSequence__PredecessorAssignment_5 ) ) )
            // InternalPDL.g:1444:1: ( ( rule__WorkSequence__PredecessorAssignment_5 ) )
            {
            // InternalPDL.g:1444:1: ( ( rule__WorkSequence__PredecessorAssignment_5 ) )
            // InternalPDL.g:1445:2: ( rule__WorkSequence__PredecessorAssignment_5 )
            {
             before(grammarAccess.getWorkSequenceAccess().getPredecessorAssignment_5()); 
            // InternalPDL.g:1446:2: ( rule__WorkSequence__PredecessorAssignment_5 )
            // InternalPDL.g:1446:3: rule__WorkSequence__PredecessorAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__PredecessorAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getWorkSequenceAccess().getPredecessorAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__5__Impl"


    // $ANTLR start "rule__WorkSequence__Group__6"
    // InternalPDL.g:1454:1: rule__WorkSequence__Group__6 : rule__WorkSequence__Group__6__Impl rule__WorkSequence__Group__7 ;
    public final void rule__WorkSequence__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1458:1: ( rule__WorkSequence__Group__6__Impl rule__WorkSequence__Group__7 )
            // InternalPDL.g:1459:2: rule__WorkSequence__Group__6__Impl rule__WorkSequence__Group__7
            {
            pushFollow(FOLLOW_4);
            rule__WorkSequence__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__6"


    // $ANTLR start "rule__WorkSequence__Group__6__Impl"
    // InternalPDL.g:1466:1: rule__WorkSequence__Group__6__Impl : ( 'successor' ) ;
    public final void rule__WorkSequence__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1470:1: ( ( 'successor' ) )
            // InternalPDL.g:1471:1: ( 'successor' )
            {
            // InternalPDL.g:1471:1: ( 'successor' )
            // InternalPDL.g:1472:2: 'successor'
            {
             before(grammarAccess.getWorkSequenceAccess().getSuccessorKeyword_6()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getSuccessorKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__6__Impl"


    // $ANTLR start "rule__WorkSequence__Group__7"
    // InternalPDL.g:1481:1: rule__WorkSequence__Group__7 : rule__WorkSequence__Group__7__Impl rule__WorkSequence__Group__8 ;
    public final void rule__WorkSequence__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1485:1: ( rule__WorkSequence__Group__7__Impl rule__WorkSequence__Group__8 )
            // InternalPDL.g:1486:2: rule__WorkSequence__Group__7__Impl rule__WorkSequence__Group__8
            {
            pushFollow(FOLLOW_18);
            rule__WorkSequence__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__7"


    // $ANTLR start "rule__WorkSequence__Group__7__Impl"
    // InternalPDL.g:1493:1: rule__WorkSequence__Group__7__Impl : ( ( rule__WorkSequence__SuccessorAssignment_7 ) ) ;
    public final void rule__WorkSequence__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1497:1: ( ( ( rule__WorkSequence__SuccessorAssignment_7 ) ) )
            // InternalPDL.g:1498:1: ( ( rule__WorkSequence__SuccessorAssignment_7 ) )
            {
            // InternalPDL.g:1498:1: ( ( rule__WorkSequence__SuccessorAssignment_7 ) )
            // InternalPDL.g:1499:2: ( rule__WorkSequence__SuccessorAssignment_7 )
            {
             before(grammarAccess.getWorkSequenceAccess().getSuccessorAssignment_7()); 
            // InternalPDL.g:1500:2: ( rule__WorkSequence__SuccessorAssignment_7 )
            // InternalPDL.g:1500:3: rule__WorkSequence__SuccessorAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__SuccessorAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getWorkSequenceAccess().getSuccessorAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__7__Impl"


    // $ANTLR start "rule__WorkSequence__Group__8"
    // InternalPDL.g:1508:1: rule__WorkSequence__Group__8 : rule__WorkSequence__Group__8__Impl rule__WorkSequence__Group__9 ;
    public final void rule__WorkSequence__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1512:1: ( rule__WorkSequence__Group__8__Impl rule__WorkSequence__Group__9 )
            // InternalPDL.g:1513:2: rule__WorkSequence__Group__8__Impl rule__WorkSequence__Group__9
            {
            pushFollow(FOLLOW_5);
            rule__WorkSequence__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__8"


    // $ANTLR start "rule__WorkSequence__Group__8__Impl"
    // InternalPDL.g:1520:1: rule__WorkSequence__Group__8__Impl : ( 'usedressource' ) ;
    public final void rule__WorkSequence__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1524:1: ( ( 'usedressource' ) )
            // InternalPDL.g:1525:1: ( 'usedressource' )
            {
            // InternalPDL.g:1525:1: ( 'usedressource' )
            // InternalPDL.g:1526:2: 'usedressource'
            {
             before(grammarAccess.getWorkSequenceAccess().getUsedressourceKeyword_8()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getUsedressourceKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__8__Impl"


    // $ANTLR start "rule__WorkSequence__Group__9"
    // InternalPDL.g:1535:1: rule__WorkSequence__Group__9 : rule__WorkSequence__Group__9__Impl rule__WorkSequence__Group__10 ;
    public final void rule__WorkSequence__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1539:1: ( rule__WorkSequence__Group__9__Impl rule__WorkSequence__Group__10 )
            // InternalPDL.g:1540:2: rule__WorkSequence__Group__9__Impl rule__WorkSequence__Group__10
            {
            pushFollow(FOLLOW_19);
            rule__WorkSequence__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__9"


    // $ANTLR start "rule__WorkSequence__Group__9__Impl"
    // InternalPDL.g:1547:1: rule__WorkSequence__Group__9__Impl : ( '{' ) ;
    public final void rule__WorkSequence__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1551:1: ( ( '{' ) )
            // InternalPDL.g:1552:1: ( '{' )
            {
            // InternalPDL.g:1552:1: ( '{' )
            // InternalPDL.g:1553:2: '{'
            {
             before(grammarAccess.getWorkSequenceAccess().getLeftCurlyBracketKeyword_9()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getLeftCurlyBracketKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__9__Impl"


    // $ANTLR start "rule__WorkSequence__Group__10"
    // InternalPDL.g:1562:1: rule__WorkSequence__Group__10 : rule__WorkSequence__Group__10__Impl rule__WorkSequence__Group__11 ;
    public final void rule__WorkSequence__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1566:1: ( rule__WorkSequence__Group__10__Impl rule__WorkSequence__Group__11 )
            // InternalPDL.g:1567:2: rule__WorkSequence__Group__10__Impl rule__WorkSequence__Group__11
            {
            pushFollow(FOLLOW_8);
            rule__WorkSequence__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__10"


    // $ANTLR start "rule__WorkSequence__Group__10__Impl"
    // InternalPDL.g:1574:1: rule__WorkSequence__Group__10__Impl : ( ( rule__WorkSequence__UsedressourceAssignment_10 ) ) ;
    public final void rule__WorkSequence__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1578:1: ( ( ( rule__WorkSequence__UsedressourceAssignment_10 ) ) )
            // InternalPDL.g:1579:1: ( ( rule__WorkSequence__UsedressourceAssignment_10 ) )
            {
            // InternalPDL.g:1579:1: ( ( rule__WorkSequence__UsedressourceAssignment_10 ) )
            // InternalPDL.g:1580:2: ( rule__WorkSequence__UsedressourceAssignment_10 )
            {
             before(grammarAccess.getWorkSequenceAccess().getUsedressourceAssignment_10()); 
            // InternalPDL.g:1581:2: ( rule__WorkSequence__UsedressourceAssignment_10 )
            // InternalPDL.g:1581:3: rule__WorkSequence__UsedressourceAssignment_10
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__UsedressourceAssignment_10();

            state._fsp--;


            }

             after(grammarAccess.getWorkSequenceAccess().getUsedressourceAssignment_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__10__Impl"


    // $ANTLR start "rule__WorkSequence__Group__11"
    // InternalPDL.g:1589:1: rule__WorkSequence__Group__11 : rule__WorkSequence__Group__11__Impl rule__WorkSequence__Group__12 ;
    public final void rule__WorkSequence__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1593:1: ( rule__WorkSequence__Group__11__Impl rule__WorkSequence__Group__12 )
            // InternalPDL.g:1594:2: rule__WorkSequence__Group__11__Impl rule__WorkSequence__Group__12
            {
            pushFollow(FOLLOW_8);
            rule__WorkSequence__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__11"


    // $ANTLR start "rule__WorkSequence__Group__11__Impl"
    // InternalPDL.g:1601:1: rule__WorkSequence__Group__11__Impl : ( ( rule__WorkSequence__Group_11__0 )* ) ;
    public final void rule__WorkSequence__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1605:1: ( ( ( rule__WorkSequence__Group_11__0 )* ) )
            // InternalPDL.g:1606:1: ( ( rule__WorkSequence__Group_11__0 )* )
            {
            // InternalPDL.g:1606:1: ( ( rule__WorkSequence__Group_11__0 )* )
            // InternalPDL.g:1607:2: ( rule__WorkSequence__Group_11__0 )*
            {
             before(grammarAccess.getWorkSequenceAccess().getGroup_11()); 
            // InternalPDL.g:1608:2: ( rule__WorkSequence__Group_11__0 )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( (LA10_0==19) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalPDL.g:1608:3: rule__WorkSequence__Group_11__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__WorkSequence__Group_11__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

             after(grammarAccess.getWorkSequenceAccess().getGroup_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__11__Impl"


    // $ANTLR start "rule__WorkSequence__Group__12"
    // InternalPDL.g:1616:1: rule__WorkSequence__Group__12 : rule__WorkSequence__Group__12__Impl rule__WorkSequence__Group__13 ;
    public final void rule__WorkSequence__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1620:1: ( rule__WorkSequence__Group__12__Impl rule__WorkSequence__Group__13 )
            // InternalPDL.g:1621:2: rule__WorkSequence__Group__12__Impl rule__WorkSequence__Group__13
            {
            pushFollow(FOLLOW_20);
            rule__WorkSequence__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__12"


    // $ANTLR start "rule__WorkSequence__Group__12__Impl"
    // InternalPDL.g:1628:1: rule__WorkSequence__Group__12__Impl : ( '}' ) ;
    public final void rule__WorkSequence__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1632:1: ( ( '}' ) )
            // InternalPDL.g:1633:1: ( '}' )
            {
            // InternalPDL.g:1633:1: ( '}' )
            // InternalPDL.g:1634:2: '}'
            {
             before(grammarAccess.getWorkSequenceAccess().getRightCurlyBracketKeyword_12()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getRightCurlyBracketKeyword_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__12__Impl"


    // $ANTLR start "rule__WorkSequence__Group__13"
    // InternalPDL.g:1643:1: rule__WorkSequence__Group__13 : rule__WorkSequence__Group__13__Impl ;
    public final void rule__WorkSequence__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1647:1: ( rule__WorkSequence__Group__13__Impl )
            // InternalPDL.g:1648:2: rule__WorkSequence__Group__13__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group__13__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__13"


    // $ANTLR start "rule__WorkSequence__Group__13__Impl"
    // InternalPDL.g:1654:1: rule__WorkSequence__Group__13__Impl : ( '}' ) ;
    public final void rule__WorkSequence__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1658:1: ( ( '}' ) )
            // InternalPDL.g:1659:1: ( '}' )
            {
            // InternalPDL.g:1659:1: ( '}' )
            // InternalPDL.g:1660:2: '}'
            {
             before(grammarAccess.getWorkSequenceAccess().getRightCurlyBracketKeyword_13()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getRightCurlyBracketKeyword_13()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group__13__Impl"


    // $ANTLR start "rule__WorkSequence__Group_11__0"
    // InternalPDL.g:1670:1: rule__WorkSequence__Group_11__0 : rule__WorkSequence__Group_11__0__Impl rule__WorkSequence__Group_11__1 ;
    public final void rule__WorkSequence__Group_11__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1674:1: ( rule__WorkSequence__Group_11__0__Impl rule__WorkSequence__Group_11__1 )
            // InternalPDL.g:1675:2: rule__WorkSequence__Group_11__0__Impl rule__WorkSequence__Group_11__1
            {
            pushFollow(FOLLOW_19);
            rule__WorkSequence__Group_11__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group_11__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group_11__0"


    // $ANTLR start "rule__WorkSequence__Group_11__0__Impl"
    // InternalPDL.g:1682:1: rule__WorkSequence__Group_11__0__Impl : ( ',' ) ;
    public final void rule__WorkSequence__Group_11__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1686:1: ( ( ',' ) )
            // InternalPDL.g:1687:1: ( ',' )
            {
            // InternalPDL.g:1687:1: ( ',' )
            // InternalPDL.g:1688:2: ','
            {
             before(grammarAccess.getWorkSequenceAccess().getCommaKeyword_11_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getWorkSequenceAccess().getCommaKeyword_11_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group_11__0__Impl"


    // $ANTLR start "rule__WorkSequence__Group_11__1"
    // InternalPDL.g:1697:1: rule__WorkSequence__Group_11__1 : rule__WorkSequence__Group_11__1__Impl ;
    public final void rule__WorkSequence__Group_11__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1701:1: ( rule__WorkSequence__Group_11__1__Impl )
            // InternalPDL.g:1702:2: rule__WorkSequence__Group_11__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__Group_11__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group_11__1"


    // $ANTLR start "rule__WorkSequence__Group_11__1__Impl"
    // InternalPDL.g:1708:1: rule__WorkSequence__Group_11__1__Impl : ( ( rule__WorkSequence__UsedressourceAssignment_11_1 ) ) ;
    public final void rule__WorkSequence__Group_11__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1712:1: ( ( ( rule__WorkSequence__UsedressourceAssignment_11_1 ) ) )
            // InternalPDL.g:1713:1: ( ( rule__WorkSequence__UsedressourceAssignment_11_1 ) )
            {
            // InternalPDL.g:1713:1: ( ( rule__WorkSequence__UsedressourceAssignment_11_1 ) )
            // InternalPDL.g:1714:2: ( rule__WorkSequence__UsedressourceAssignment_11_1 )
            {
             before(grammarAccess.getWorkSequenceAccess().getUsedressourceAssignment_11_1()); 
            // InternalPDL.g:1715:2: ( rule__WorkSequence__UsedressourceAssignment_11_1 )
            // InternalPDL.g:1715:3: rule__WorkSequence__UsedressourceAssignment_11_1
            {
            pushFollow(FOLLOW_2);
            rule__WorkSequence__UsedressourceAssignment_11_1();

            state._fsp--;


            }

             after(grammarAccess.getWorkSequenceAccess().getUsedressourceAssignment_11_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__Group_11__1__Impl"


    // $ANTLR start "rule__Guidance__Group__0"
    // InternalPDL.g:1724:1: rule__Guidance__Group__0 : rule__Guidance__Group__0__Impl rule__Guidance__Group__1 ;
    public final void rule__Guidance__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1728:1: ( rule__Guidance__Group__0__Impl rule__Guidance__Group__1 )
            // InternalPDL.g:1729:2: rule__Guidance__Group__0__Impl rule__Guidance__Group__1
            {
            pushFollow(FOLLOW_5);
            rule__Guidance__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__0"


    // $ANTLR start "rule__Guidance__Group__0__Impl"
    // InternalPDL.g:1736:1: rule__Guidance__Group__0__Impl : ( 'Guidance' ) ;
    public final void rule__Guidance__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1740:1: ( ( 'Guidance' ) )
            // InternalPDL.g:1741:1: ( 'Guidance' )
            {
            // InternalPDL.g:1741:1: ( 'Guidance' )
            // InternalPDL.g:1742:2: 'Guidance'
            {
             before(grammarAccess.getGuidanceAccess().getGuidanceKeyword_0()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getGuidanceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__0__Impl"


    // $ANTLR start "rule__Guidance__Group__1"
    // InternalPDL.g:1751:1: rule__Guidance__Group__1 : rule__Guidance__Group__1__Impl rule__Guidance__Group__2 ;
    public final void rule__Guidance__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1755:1: ( rule__Guidance__Group__1__Impl rule__Guidance__Group__2 )
            // InternalPDL.g:1756:2: rule__Guidance__Group__1__Impl rule__Guidance__Group__2
            {
            pushFollow(FOLLOW_21);
            rule__Guidance__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__1"


    // $ANTLR start "rule__Guidance__Group__1__Impl"
    // InternalPDL.g:1763:1: rule__Guidance__Group__1__Impl : ( '{' ) ;
    public final void rule__Guidance__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1767:1: ( ( '{' ) )
            // InternalPDL.g:1768:1: ( '{' )
            {
            // InternalPDL.g:1768:1: ( '{' )
            // InternalPDL.g:1769:2: '{'
            {
             before(grammarAccess.getGuidanceAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__1__Impl"


    // $ANTLR start "rule__Guidance__Group__2"
    // InternalPDL.g:1778:1: rule__Guidance__Group__2 : rule__Guidance__Group__2__Impl rule__Guidance__Group__3 ;
    public final void rule__Guidance__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1782:1: ( rule__Guidance__Group__2__Impl rule__Guidance__Group__3 )
            // InternalPDL.g:1783:2: rule__Guidance__Group__2__Impl rule__Guidance__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__Guidance__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__2"


    // $ANTLR start "rule__Guidance__Group__2__Impl"
    // InternalPDL.g:1790:1: rule__Guidance__Group__2__Impl : ( 'text' ) ;
    public final void rule__Guidance__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1794:1: ( ( 'text' ) )
            // InternalPDL.g:1795:1: ( 'text' )
            {
            // InternalPDL.g:1795:1: ( 'text' )
            // InternalPDL.g:1796:2: 'text'
            {
             before(grammarAccess.getGuidanceAccess().getTextKeyword_2()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getTextKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__2__Impl"


    // $ANTLR start "rule__Guidance__Group__3"
    // InternalPDL.g:1805:1: rule__Guidance__Group__3 : rule__Guidance__Group__3__Impl rule__Guidance__Group__4 ;
    public final void rule__Guidance__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1809:1: ( rule__Guidance__Group__3__Impl rule__Guidance__Group__4 )
            // InternalPDL.g:1810:2: rule__Guidance__Group__3__Impl rule__Guidance__Group__4
            {
            pushFollow(FOLLOW_22);
            rule__Guidance__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__3"


    // $ANTLR start "rule__Guidance__Group__3__Impl"
    // InternalPDL.g:1817:1: rule__Guidance__Group__3__Impl : ( ( rule__Guidance__TextAssignment_3 ) ) ;
    public final void rule__Guidance__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1821:1: ( ( ( rule__Guidance__TextAssignment_3 ) ) )
            // InternalPDL.g:1822:1: ( ( rule__Guidance__TextAssignment_3 ) )
            {
            // InternalPDL.g:1822:1: ( ( rule__Guidance__TextAssignment_3 ) )
            // InternalPDL.g:1823:2: ( rule__Guidance__TextAssignment_3 )
            {
             before(grammarAccess.getGuidanceAccess().getTextAssignment_3()); 
            // InternalPDL.g:1824:2: ( rule__Guidance__TextAssignment_3 )
            // InternalPDL.g:1824:3: rule__Guidance__TextAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Guidance__TextAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getGuidanceAccess().getTextAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__3__Impl"


    // $ANTLR start "rule__Guidance__Group__4"
    // InternalPDL.g:1832:1: rule__Guidance__Group__4 : rule__Guidance__Group__4__Impl rule__Guidance__Group__5 ;
    public final void rule__Guidance__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1836:1: ( rule__Guidance__Group__4__Impl rule__Guidance__Group__5 )
            // InternalPDL.g:1837:2: rule__Guidance__Group__4__Impl rule__Guidance__Group__5
            {
            pushFollow(FOLLOW_22);
            rule__Guidance__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__4"


    // $ANTLR start "rule__Guidance__Group__4__Impl"
    // InternalPDL.g:1844:1: rule__Guidance__Group__4__Impl : ( ( rule__Guidance__Group_4__0 )? ) ;
    public final void rule__Guidance__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1848:1: ( ( ( rule__Guidance__Group_4__0 )? ) )
            // InternalPDL.g:1849:1: ( ( rule__Guidance__Group_4__0 )? )
            {
            // InternalPDL.g:1849:1: ( ( rule__Guidance__Group_4__0 )? )
            // InternalPDL.g:1850:2: ( rule__Guidance__Group_4__0 )?
            {
             before(grammarAccess.getGuidanceAccess().getGroup_4()); 
            // InternalPDL.g:1851:2: ( rule__Guidance__Group_4__0 )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==32) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalPDL.g:1851:3: rule__Guidance__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Guidance__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getGuidanceAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__4__Impl"


    // $ANTLR start "rule__Guidance__Group__5"
    // InternalPDL.g:1859:1: rule__Guidance__Group__5 : rule__Guidance__Group__5__Impl ;
    public final void rule__Guidance__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1863:1: ( rule__Guidance__Group__5__Impl )
            // InternalPDL.g:1864:2: rule__Guidance__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Guidance__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__5"


    // $ANTLR start "rule__Guidance__Group__5__Impl"
    // InternalPDL.g:1870:1: rule__Guidance__Group__5__Impl : ( '}' ) ;
    public final void rule__Guidance__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1874:1: ( ( '}' ) )
            // InternalPDL.g:1875:1: ( '}' )
            {
            // InternalPDL.g:1875:1: ( '}' )
            // InternalPDL.g:1876:2: '}'
            {
             before(grammarAccess.getGuidanceAccess().getRightCurlyBracketKeyword_5()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group__5__Impl"


    // $ANTLR start "rule__Guidance__Group_4__0"
    // InternalPDL.g:1886:1: rule__Guidance__Group_4__0 : rule__Guidance__Group_4__0__Impl rule__Guidance__Group_4__1 ;
    public final void rule__Guidance__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1890:1: ( rule__Guidance__Group_4__0__Impl rule__Guidance__Group_4__1 )
            // InternalPDL.g:1891:2: rule__Guidance__Group_4__0__Impl rule__Guidance__Group_4__1
            {
            pushFollow(FOLLOW_12);
            rule__Guidance__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__0"


    // $ANTLR start "rule__Guidance__Group_4__0__Impl"
    // InternalPDL.g:1898:1: rule__Guidance__Group_4__0__Impl : ( 'element' ) ;
    public final void rule__Guidance__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1902:1: ( ( 'element' ) )
            // InternalPDL.g:1903:1: ( 'element' )
            {
            // InternalPDL.g:1903:1: ( 'element' )
            // InternalPDL.g:1904:2: 'element'
            {
             before(grammarAccess.getGuidanceAccess().getElementKeyword_4_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getElementKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__0__Impl"


    // $ANTLR start "rule__Guidance__Group_4__1"
    // InternalPDL.g:1913:1: rule__Guidance__Group_4__1 : rule__Guidance__Group_4__1__Impl rule__Guidance__Group_4__2 ;
    public final void rule__Guidance__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1917:1: ( rule__Guidance__Group_4__1__Impl rule__Guidance__Group_4__2 )
            // InternalPDL.g:1918:2: rule__Guidance__Group_4__1__Impl rule__Guidance__Group_4__2
            {
            pushFollow(FOLLOW_4);
            rule__Guidance__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__1"


    // $ANTLR start "rule__Guidance__Group_4__1__Impl"
    // InternalPDL.g:1925:1: rule__Guidance__Group_4__1__Impl : ( '(' ) ;
    public final void rule__Guidance__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1929:1: ( ( '(' ) )
            // InternalPDL.g:1930:1: ( '(' )
            {
            // InternalPDL.g:1930:1: ( '(' )
            // InternalPDL.g:1931:2: '('
            {
             before(grammarAccess.getGuidanceAccess().getLeftParenthesisKeyword_4_1()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getLeftParenthesisKeyword_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__1__Impl"


    // $ANTLR start "rule__Guidance__Group_4__2"
    // InternalPDL.g:1940:1: rule__Guidance__Group_4__2 : rule__Guidance__Group_4__2__Impl rule__Guidance__Group_4__3 ;
    public final void rule__Guidance__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1944:1: ( rule__Guidance__Group_4__2__Impl rule__Guidance__Group_4__3 )
            // InternalPDL.g:1945:2: rule__Guidance__Group_4__2__Impl rule__Guidance__Group_4__3
            {
            pushFollow(FOLLOW_13);
            rule__Guidance__Group_4__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group_4__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__2"


    // $ANTLR start "rule__Guidance__Group_4__2__Impl"
    // InternalPDL.g:1952:1: rule__Guidance__Group_4__2__Impl : ( ( rule__Guidance__ElementAssignment_4_2 ) ) ;
    public final void rule__Guidance__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1956:1: ( ( ( rule__Guidance__ElementAssignment_4_2 ) ) )
            // InternalPDL.g:1957:1: ( ( rule__Guidance__ElementAssignment_4_2 ) )
            {
            // InternalPDL.g:1957:1: ( ( rule__Guidance__ElementAssignment_4_2 ) )
            // InternalPDL.g:1958:2: ( rule__Guidance__ElementAssignment_4_2 )
            {
             before(grammarAccess.getGuidanceAccess().getElementAssignment_4_2()); 
            // InternalPDL.g:1959:2: ( rule__Guidance__ElementAssignment_4_2 )
            // InternalPDL.g:1959:3: rule__Guidance__ElementAssignment_4_2
            {
            pushFollow(FOLLOW_2);
            rule__Guidance__ElementAssignment_4_2();

            state._fsp--;


            }

             after(grammarAccess.getGuidanceAccess().getElementAssignment_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__2__Impl"


    // $ANTLR start "rule__Guidance__Group_4__3"
    // InternalPDL.g:1967:1: rule__Guidance__Group_4__3 : rule__Guidance__Group_4__3__Impl rule__Guidance__Group_4__4 ;
    public final void rule__Guidance__Group_4__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1971:1: ( rule__Guidance__Group_4__3__Impl rule__Guidance__Group_4__4 )
            // InternalPDL.g:1972:2: rule__Guidance__Group_4__3__Impl rule__Guidance__Group_4__4
            {
            pushFollow(FOLLOW_13);
            rule__Guidance__Group_4__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group_4__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__3"


    // $ANTLR start "rule__Guidance__Group_4__3__Impl"
    // InternalPDL.g:1979:1: rule__Guidance__Group_4__3__Impl : ( ( rule__Guidance__Group_4_3__0 )* ) ;
    public final void rule__Guidance__Group_4__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1983:1: ( ( ( rule__Guidance__Group_4_3__0 )* ) )
            // InternalPDL.g:1984:1: ( ( rule__Guidance__Group_4_3__0 )* )
            {
            // InternalPDL.g:1984:1: ( ( rule__Guidance__Group_4_3__0 )* )
            // InternalPDL.g:1985:2: ( rule__Guidance__Group_4_3__0 )*
            {
             before(grammarAccess.getGuidanceAccess().getGroup_4_3()); 
            // InternalPDL.g:1986:2: ( rule__Guidance__Group_4_3__0 )*
            loop12:
            do {
                int alt12=2;
                int LA12_0 = input.LA(1);

                if ( (LA12_0==19) ) {
                    alt12=1;
                }


                switch (alt12) {
            	case 1 :
            	    // InternalPDL.g:1986:3: rule__Guidance__Group_4_3__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__Guidance__Group_4_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop12;
                }
            } while (true);

             after(grammarAccess.getGuidanceAccess().getGroup_4_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__3__Impl"


    // $ANTLR start "rule__Guidance__Group_4__4"
    // InternalPDL.g:1994:1: rule__Guidance__Group_4__4 : rule__Guidance__Group_4__4__Impl ;
    public final void rule__Guidance__Group_4__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:1998:1: ( rule__Guidance__Group_4__4__Impl )
            // InternalPDL.g:1999:2: rule__Guidance__Group_4__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Guidance__Group_4__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__4"


    // $ANTLR start "rule__Guidance__Group_4__4__Impl"
    // InternalPDL.g:2005:1: rule__Guidance__Group_4__4__Impl : ( ')' ) ;
    public final void rule__Guidance__Group_4__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2009:1: ( ( ')' ) )
            // InternalPDL.g:2010:1: ( ')' )
            {
            // InternalPDL.g:2010:1: ( ')' )
            // InternalPDL.g:2011:2: ')'
            {
             before(grammarAccess.getGuidanceAccess().getRightParenthesisKeyword_4_4()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getRightParenthesisKeyword_4_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4__4__Impl"


    // $ANTLR start "rule__Guidance__Group_4_3__0"
    // InternalPDL.g:2021:1: rule__Guidance__Group_4_3__0 : rule__Guidance__Group_4_3__0__Impl rule__Guidance__Group_4_3__1 ;
    public final void rule__Guidance__Group_4_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2025:1: ( rule__Guidance__Group_4_3__0__Impl rule__Guidance__Group_4_3__1 )
            // InternalPDL.g:2026:2: rule__Guidance__Group_4_3__0__Impl rule__Guidance__Group_4_3__1
            {
            pushFollow(FOLLOW_4);
            rule__Guidance__Group_4_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Guidance__Group_4_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4_3__0"


    // $ANTLR start "rule__Guidance__Group_4_3__0__Impl"
    // InternalPDL.g:2033:1: rule__Guidance__Group_4_3__0__Impl : ( ',' ) ;
    public final void rule__Guidance__Group_4_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2037:1: ( ( ',' ) )
            // InternalPDL.g:2038:1: ( ',' )
            {
            // InternalPDL.g:2038:1: ( ',' )
            // InternalPDL.g:2039:2: ','
            {
             before(grammarAccess.getGuidanceAccess().getCommaKeyword_4_3_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getGuidanceAccess().getCommaKeyword_4_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4_3__0__Impl"


    // $ANTLR start "rule__Guidance__Group_4_3__1"
    // InternalPDL.g:2048:1: rule__Guidance__Group_4_3__1 : rule__Guidance__Group_4_3__1__Impl ;
    public final void rule__Guidance__Group_4_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2052:1: ( rule__Guidance__Group_4_3__1__Impl )
            // InternalPDL.g:2053:2: rule__Guidance__Group_4_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Guidance__Group_4_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4_3__1"


    // $ANTLR start "rule__Guidance__Group_4_3__1__Impl"
    // InternalPDL.g:2059:1: rule__Guidance__Group_4_3__1__Impl : ( ( rule__Guidance__ElementAssignment_4_3_1 ) ) ;
    public final void rule__Guidance__Group_4_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2063:1: ( ( ( rule__Guidance__ElementAssignment_4_3_1 ) ) )
            // InternalPDL.g:2064:1: ( ( rule__Guidance__ElementAssignment_4_3_1 ) )
            {
            // InternalPDL.g:2064:1: ( ( rule__Guidance__ElementAssignment_4_3_1 ) )
            // InternalPDL.g:2065:2: ( rule__Guidance__ElementAssignment_4_3_1 )
            {
             before(grammarAccess.getGuidanceAccess().getElementAssignment_4_3_1()); 
            // InternalPDL.g:2066:2: ( rule__Guidance__ElementAssignment_4_3_1 )
            // InternalPDL.g:2066:3: rule__Guidance__ElementAssignment_4_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Guidance__ElementAssignment_4_3_1();

            state._fsp--;


            }

             after(grammarAccess.getGuidanceAccess().getElementAssignment_4_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__Group_4_3__1__Impl"


    // $ANTLR start "rule__UsedRessource__Group__0"
    // InternalPDL.g:2075:1: rule__UsedRessource__Group__0 : rule__UsedRessource__Group__0__Impl rule__UsedRessource__Group__1 ;
    public final void rule__UsedRessource__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2079:1: ( rule__UsedRessource__Group__0__Impl rule__UsedRessource__Group__1 )
            // InternalPDL.g:2080:2: rule__UsedRessource__Group__0__Impl rule__UsedRessource__Group__1
            {
            pushFollow(FOLLOW_5);
            rule__UsedRessource__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__0"


    // $ANTLR start "rule__UsedRessource__Group__0__Impl"
    // InternalPDL.g:2087:1: rule__UsedRessource__Group__0__Impl : ( 'UsedRessource' ) ;
    public final void rule__UsedRessource__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2091:1: ( ( 'UsedRessource' ) )
            // InternalPDL.g:2092:1: ( 'UsedRessource' )
            {
            // InternalPDL.g:2092:1: ( 'UsedRessource' )
            // InternalPDL.g:2093:2: 'UsedRessource'
            {
             before(grammarAccess.getUsedRessourceAccess().getUsedRessourceKeyword_0()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getUsedRessourceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__0__Impl"


    // $ANTLR start "rule__UsedRessource__Group__1"
    // InternalPDL.g:2102:1: rule__UsedRessource__Group__1 : rule__UsedRessource__Group__1__Impl rule__UsedRessource__Group__2 ;
    public final void rule__UsedRessource__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2106:1: ( rule__UsedRessource__Group__1__Impl rule__UsedRessource__Group__2 )
            // InternalPDL.g:2107:2: rule__UsedRessource__Group__1__Impl rule__UsedRessource__Group__2
            {
            pushFollow(FOLLOW_23);
            rule__UsedRessource__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__1"


    // $ANTLR start "rule__UsedRessource__Group__1__Impl"
    // InternalPDL.g:2114:1: rule__UsedRessource__Group__1__Impl : ( '{' ) ;
    public final void rule__UsedRessource__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2118:1: ( ( '{' ) )
            // InternalPDL.g:2119:1: ( '{' )
            {
            // InternalPDL.g:2119:1: ( '{' )
            // InternalPDL.g:2120:2: '{'
            {
             before(grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__1__Impl"


    // $ANTLR start "rule__UsedRessource__Group__2"
    // InternalPDL.g:2129:1: rule__UsedRessource__Group__2 : rule__UsedRessource__Group__2__Impl rule__UsedRessource__Group__3 ;
    public final void rule__UsedRessource__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2133:1: ( rule__UsedRessource__Group__2__Impl rule__UsedRessource__Group__3 )
            // InternalPDL.g:2134:2: rule__UsedRessource__Group__2__Impl rule__UsedRessource__Group__3
            {
            pushFollow(FOLLOW_23);
            rule__UsedRessource__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__2"


    // $ANTLR start "rule__UsedRessource__Group__2__Impl"
    // InternalPDL.g:2141:1: rule__UsedRessource__Group__2__Impl : ( ( rule__UsedRessource__Group_2__0 )? ) ;
    public final void rule__UsedRessource__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2145:1: ( ( ( rule__UsedRessource__Group_2__0 )? ) )
            // InternalPDL.g:2146:1: ( ( rule__UsedRessource__Group_2__0 )? )
            {
            // InternalPDL.g:2146:1: ( ( rule__UsedRessource__Group_2__0 )? )
            // InternalPDL.g:2147:2: ( rule__UsedRessource__Group_2__0 )?
            {
             before(grammarAccess.getUsedRessourceAccess().getGroup_2()); 
            // InternalPDL.g:2148:2: ( rule__UsedRessource__Group_2__0 )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==35) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalPDL.g:2148:3: rule__UsedRessource__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UsedRessource__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getUsedRessourceAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__2__Impl"


    // $ANTLR start "rule__UsedRessource__Group__3"
    // InternalPDL.g:2156:1: rule__UsedRessource__Group__3 : rule__UsedRessource__Group__3__Impl rule__UsedRessource__Group__4 ;
    public final void rule__UsedRessource__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2160:1: ( rule__UsedRessource__Group__3__Impl rule__UsedRessource__Group__4 )
            // InternalPDL.g:2161:2: rule__UsedRessource__Group__3__Impl rule__UsedRessource__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__UsedRessource__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__3"


    // $ANTLR start "rule__UsedRessource__Group__3__Impl"
    // InternalPDL.g:2168:1: rule__UsedRessource__Group__3__Impl : ( 'ressource' ) ;
    public final void rule__UsedRessource__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2172:1: ( ( 'ressource' ) )
            // InternalPDL.g:2173:1: ( 'ressource' )
            {
            // InternalPDL.g:2173:1: ( 'ressource' )
            // InternalPDL.g:2174:2: 'ressource'
            {
             before(grammarAccess.getUsedRessourceAccess().getRessourceKeyword_3()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getRessourceKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__3__Impl"


    // $ANTLR start "rule__UsedRessource__Group__4"
    // InternalPDL.g:2183:1: rule__UsedRessource__Group__4 : rule__UsedRessource__Group__4__Impl rule__UsedRessource__Group__5 ;
    public final void rule__UsedRessource__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2187:1: ( rule__UsedRessource__Group__4__Impl rule__UsedRessource__Group__5 )
            // InternalPDL.g:2188:2: rule__UsedRessource__Group__4__Impl rule__UsedRessource__Group__5
            {
            pushFollow(FOLLOW_24);
            rule__UsedRessource__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__4"


    // $ANTLR start "rule__UsedRessource__Group__4__Impl"
    // InternalPDL.g:2195:1: rule__UsedRessource__Group__4__Impl : ( '{' ) ;
    public final void rule__UsedRessource__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2199:1: ( ( '{' ) )
            // InternalPDL.g:2200:1: ( '{' )
            {
            // InternalPDL.g:2200:1: ( '{' )
            // InternalPDL.g:2201:2: '{'
            {
             before(grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_4()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__4__Impl"


    // $ANTLR start "rule__UsedRessource__Group__5"
    // InternalPDL.g:2210:1: rule__UsedRessource__Group__5 : rule__UsedRessource__Group__5__Impl rule__UsedRessource__Group__6 ;
    public final void rule__UsedRessource__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2214:1: ( rule__UsedRessource__Group__5__Impl rule__UsedRessource__Group__6 )
            // InternalPDL.g:2215:2: rule__UsedRessource__Group__5__Impl rule__UsedRessource__Group__6
            {
            pushFollow(FOLLOW_8);
            rule__UsedRessource__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__5"


    // $ANTLR start "rule__UsedRessource__Group__5__Impl"
    // InternalPDL.g:2222:1: rule__UsedRessource__Group__5__Impl : ( ( rule__UsedRessource__RessourceAssignment_5 ) ) ;
    public final void rule__UsedRessource__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2226:1: ( ( ( rule__UsedRessource__RessourceAssignment_5 ) ) )
            // InternalPDL.g:2227:1: ( ( rule__UsedRessource__RessourceAssignment_5 ) )
            {
            // InternalPDL.g:2227:1: ( ( rule__UsedRessource__RessourceAssignment_5 ) )
            // InternalPDL.g:2228:2: ( rule__UsedRessource__RessourceAssignment_5 )
            {
             before(grammarAccess.getUsedRessourceAccess().getRessourceAssignment_5()); 
            // InternalPDL.g:2229:2: ( rule__UsedRessource__RessourceAssignment_5 )
            // InternalPDL.g:2229:3: rule__UsedRessource__RessourceAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__RessourceAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getUsedRessourceAccess().getRessourceAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__5__Impl"


    // $ANTLR start "rule__UsedRessource__Group__6"
    // InternalPDL.g:2237:1: rule__UsedRessource__Group__6 : rule__UsedRessource__Group__6__Impl rule__UsedRessource__Group__7 ;
    public final void rule__UsedRessource__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2241:1: ( rule__UsedRessource__Group__6__Impl rule__UsedRessource__Group__7 )
            // InternalPDL.g:2242:2: rule__UsedRessource__Group__6__Impl rule__UsedRessource__Group__7
            {
            pushFollow(FOLLOW_8);
            rule__UsedRessource__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__6"


    // $ANTLR start "rule__UsedRessource__Group__6__Impl"
    // InternalPDL.g:2249:1: rule__UsedRessource__Group__6__Impl : ( ( rule__UsedRessource__Group_6__0 )* ) ;
    public final void rule__UsedRessource__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2253:1: ( ( ( rule__UsedRessource__Group_6__0 )* ) )
            // InternalPDL.g:2254:1: ( ( rule__UsedRessource__Group_6__0 )* )
            {
            // InternalPDL.g:2254:1: ( ( rule__UsedRessource__Group_6__0 )* )
            // InternalPDL.g:2255:2: ( rule__UsedRessource__Group_6__0 )*
            {
             before(grammarAccess.getUsedRessourceAccess().getGroup_6()); 
            // InternalPDL.g:2256:2: ( rule__UsedRessource__Group_6__0 )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==19) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalPDL.g:2256:3: rule__UsedRessource__Group_6__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__UsedRessource__Group_6__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);

             after(grammarAccess.getUsedRessourceAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__6__Impl"


    // $ANTLR start "rule__UsedRessource__Group__7"
    // InternalPDL.g:2264:1: rule__UsedRessource__Group__7 : rule__UsedRessource__Group__7__Impl rule__UsedRessource__Group__8 ;
    public final void rule__UsedRessource__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2268:1: ( rule__UsedRessource__Group__7__Impl rule__UsedRessource__Group__8 )
            // InternalPDL.g:2269:2: rule__UsedRessource__Group__7__Impl rule__UsedRessource__Group__8
            {
            pushFollow(FOLLOW_20);
            rule__UsedRessource__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__7"


    // $ANTLR start "rule__UsedRessource__Group__7__Impl"
    // InternalPDL.g:2276:1: rule__UsedRessource__Group__7__Impl : ( '}' ) ;
    public final void rule__UsedRessource__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2280:1: ( ( '}' ) )
            // InternalPDL.g:2281:1: ( '}' )
            {
            // InternalPDL.g:2281:1: ( '}' )
            // InternalPDL.g:2282:2: '}'
            {
             before(grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_7()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__7__Impl"


    // $ANTLR start "rule__UsedRessource__Group__8"
    // InternalPDL.g:2291:1: rule__UsedRessource__Group__8 : rule__UsedRessource__Group__8__Impl ;
    public final void rule__UsedRessource__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2295:1: ( rule__UsedRessource__Group__8__Impl )
            // InternalPDL.g:2296:2: rule__UsedRessource__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group__8__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__8"


    // $ANTLR start "rule__UsedRessource__Group__8__Impl"
    // InternalPDL.g:2302:1: rule__UsedRessource__Group__8__Impl : ( '}' ) ;
    public final void rule__UsedRessource__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2306:1: ( ( '}' ) )
            // InternalPDL.g:2307:1: ( '}' )
            {
            // InternalPDL.g:2307:1: ( '}' )
            // InternalPDL.g:2308:2: '}'
            {
             before(grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_8()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group__8__Impl"


    // $ANTLR start "rule__UsedRessource__Group_2__0"
    // InternalPDL.g:2318:1: rule__UsedRessource__Group_2__0 : rule__UsedRessource__Group_2__0__Impl rule__UsedRessource__Group_2__1 ;
    public final void rule__UsedRessource__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2322:1: ( rule__UsedRessource__Group_2__0__Impl rule__UsedRessource__Group_2__1 )
            // InternalPDL.g:2323:2: rule__UsedRessource__Group_2__0__Impl rule__UsedRessource__Group_2__1
            {
            pushFollow(FOLLOW_5);
            rule__UsedRessource__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__0"


    // $ANTLR start "rule__UsedRessource__Group_2__0__Impl"
    // InternalPDL.g:2330:1: rule__UsedRessource__Group_2__0__Impl : ( 'usedQuantity' ) ;
    public final void rule__UsedRessource__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2334:1: ( ( 'usedQuantity' ) )
            // InternalPDL.g:2335:1: ( 'usedQuantity' )
            {
            // InternalPDL.g:2335:1: ( 'usedQuantity' )
            // InternalPDL.g:2336:2: 'usedQuantity'
            {
             before(grammarAccess.getUsedRessourceAccess().getUsedQuantityKeyword_2_0()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getUsedQuantityKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__0__Impl"


    // $ANTLR start "rule__UsedRessource__Group_2__1"
    // InternalPDL.g:2345:1: rule__UsedRessource__Group_2__1 : rule__UsedRessource__Group_2__1__Impl rule__UsedRessource__Group_2__2 ;
    public final void rule__UsedRessource__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2349:1: ( rule__UsedRessource__Group_2__1__Impl rule__UsedRessource__Group_2__2 )
            // InternalPDL.g:2350:2: rule__UsedRessource__Group_2__1__Impl rule__UsedRessource__Group_2__2
            {
            pushFollow(FOLLOW_25);
            rule__UsedRessource__Group_2__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_2__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__1"


    // $ANTLR start "rule__UsedRessource__Group_2__1__Impl"
    // InternalPDL.g:2357:1: rule__UsedRessource__Group_2__1__Impl : ( '{' ) ;
    public final void rule__UsedRessource__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2361:1: ( ( '{' ) )
            // InternalPDL.g:2362:1: ( '{' )
            {
            // InternalPDL.g:2362:1: ( '{' )
            // InternalPDL.g:2363:2: '{'
            {
             before(grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_2_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getLeftCurlyBracketKeyword_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__1__Impl"


    // $ANTLR start "rule__UsedRessource__Group_2__2"
    // InternalPDL.g:2372:1: rule__UsedRessource__Group_2__2 : rule__UsedRessource__Group_2__2__Impl rule__UsedRessource__Group_2__3 ;
    public final void rule__UsedRessource__Group_2__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2376:1: ( rule__UsedRessource__Group_2__2__Impl rule__UsedRessource__Group_2__3 )
            // InternalPDL.g:2377:2: rule__UsedRessource__Group_2__2__Impl rule__UsedRessource__Group_2__3
            {
            pushFollow(FOLLOW_8);
            rule__UsedRessource__Group_2__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_2__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__2"


    // $ANTLR start "rule__UsedRessource__Group_2__2__Impl"
    // InternalPDL.g:2384:1: rule__UsedRessource__Group_2__2__Impl : ( ( rule__UsedRessource__UsedQuantityAssignment_2_2 ) ) ;
    public final void rule__UsedRessource__Group_2__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2388:1: ( ( ( rule__UsedRessource__UsedQuantityAssignment_2_2 ) ) )
            // InternalPDL.g:2389:1: ( ( rule__UsedRessource__UsedQuantityAssignment_2_2 ) )
            {
            // InternalPDL.g:2389:1: ( ( rule__UsedRessource__UsedQuantityAssignment_2_2 ) )
            // InternalPDL.g:2390:2: ( rule__UsedRessource__UsedQuantityAssignment_2_2 )
            {
             before(grammarAccess.getUsedRessourceAccess().getUsedQuantityAssignment_2_2()); 
            // InternalPDL.g:2391:2: ( rule__UsedRessource__UsedQuantityAssignment_2_2 )
            // InternalPDL.g:2391:3: rule__UsedRessource__UsedQuantityAssignment_2_2
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__UsedQuantityAssignment_2_2();

            state._fsp--;


            }

             after(grammarAccess.getUsedRessourceAccess().getUsedQuantityAssignment_2_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__2__Impl"


    // $ANTLR start "rule__UsedRessource__Group_2__3"
    // InternalPDL.g:2399:1: rule__UsedRessource__Group_2__3 : rule__UsedRessource__Group_2__3__Impl rule__UsedRessource__Group_2__4 ;
    public final void rule__UsedRessource__Group_2__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2403:1: ( rule__UsedRessource__Group_2__3__Impl rule__UsedRessource__Group_2__4 )
            // InternalPDL.g:2404:2: rule__UsedRessource__Group_2__3__Impl rule__UsedRessource__Group_2__4
            {
            pushFollow(FOLLOW_8);
            rule__UsedRessource__Group_2__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_2__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__3"


    // $ANTLR start "rule__UsedRessource__Group_2__3__Impl"
    // InternalPDL.g:2411:1: rule__UsedRessource__Group_2__3__Impl : ( ( rule__UsedRessource__Group_2_3__0 )* ) ;
    public final void rule__UsedRessource__Group_2__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2415:1: ( ( ( rule__UsedRessource__Group_2_3__0 )* ) )
            // InternalPDL.g:2416:1: ( ( rule__UsedRessource__Group_2_3__0 )* )
            {
            // InternalPDL.g:2416:1: ( ( rule__UsedRessource__Group_2_3__0 )* )
            // InternalPDL.g:2417:2: ( rule__UsedRessource__Group_2_3__0 )*
            {
             before(grammarAccess.getUsedRessourceAccess().getGroup_2_3()); 
            // InternalPDL.g:2418:2: ( rule__UsedRessource__Group_2_3__0 )*
            loop15:
            do {
                int alt15=2;
                int LA15_0 = input.LA(1);

                if ( (LA15_0==19) ) {
                    alt15=1;
                }


                switch (alt15) {
            	case 1 :
            	    // InternalPDL.g:2418:3: rule__UsedRessource__Group_2_3__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__UsedRessource__Group_2_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop15;
                }
            } while (true);

             after(grammarAccess.getUsedRessourceAccess().getGroup_2_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__3__Impl"


    // $ANTLR start "rule__UsedRessource__Group_2__4"
    // InternalPDL.g:2426:1: rule__UsedRessource__Group_2__4 : rule__UsedRessource__Group_2__4__Impl ;
    public final void rule__UsedRessource__Group_2__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2430:1: ( rule__UsedRessource__Group_2__4__Impl )
            // InternalPDL.g:2431:2: rule__UsedRessource__Group_2__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_2__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__4"


    // $ANTLR start "rule__UsedRessource__Group_2__4__Impl"
    // InternalPDL.g:2437:1: rule__UsedRessource__Group_2__4__Impl : ( '}' ) ;
    public final void rule__UsedRessource__Group_2__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2441:1: ( ( '}' ) )
            // InternalPDL.g:2442:1: ( '}' )
            {
            // InternalPDL.g:2442:1: ( '}' )
            // InternalPDL.g:2443:2: '}'
            {
             before(grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_2_4()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getRightCurlyBracketKeyword_2_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2__4__Impl"


    // $ANTLR start "rule__UsedRessource__Group_2_3__0"
    // InternalPDL.g:2453:1: rule__UsedRessource__Group_2_3__0 : rule__UsedRessource__Group_2_3__0__Impl rule__UsedRessource__Group_2_3__1 ;
    public final void rule__UsedRessource__Group_2_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2457:1: ( rule__UsedRessource__Group_2_3__0__Impl rule__UsedRessource__Group_2_3__1 )
            // InternalPDL.g:2458:2: rule__UsedRessource__Group_2_3__0__Impl rule__UsedRessource__Group_2_3__1
            {
            pushFollow(FOLLOW_25);
            rule__UsedRessource__Group_2_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_2_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2_3__0"


    // $ANTLR start "rule__UsedRessource__Group_2_3__0__Impl"
    // InternalPDL.g:2465:1: rule__UsedRessource__Group_2_3__0__Impl : ( ',' ) ;
    public final void rule__UsedRessource__Group_2_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2469:1: ( ( ',' ) )
            // InternalPDL.g:2470:1: ( ',' )
            {
            // InternalPDL.g:2470:1: ( ',' )
            // InternalPDL.g:2471:2: ','
            {
             before(grammarAccess.getUsedRessourceAccess().getCommaKeyword_2_3_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getCommaKeyword_2_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2_3__0__Impl"


    // $ANTLR start "rule__UsedRessource__Group_2_3__1"
    // InternalPDL.g:2480:1: rule__UsedRessource__Group_2_3__1 : rule__UsedRessource__Group_2_3__1__Impl ;
    public final void rule__UsedRessource__Group_2_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2484:1: ( rule__UsedRessource__Group_2_3__1__Impl )
            // InternalPDL.g:2485:2: rule__UsedRessource__Group_2_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_2_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2_3__1"


    // $ANTLR start "rule__UsedRessource__Group_2_3__1__Impl"
    // InternalPDL.g:2491:1: rule__UsedRessource__Group_2_3__1__Impl : ( ( rule__UsedRessource__UsedQuantityAssignment_2_3_1 ) ) ;
    public final void rule__UsedRessource__Group_2_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2495:1: ( ( ( rule__UsedRessource__UsedQuantityAssignment_2_3_1 ) ) )
            // InternalPDL.g:2496:1: ( ( rule__UsedRessource__UsedQuantityAssignment_2_3_1 ) )
            {
            // InternalPDL.g:2496:1: ( ( rule__UsedRessource__UsedQuantityAssignment_2_3_1 ) )
            // InternalPDL.g:2497:2: ( rule__UsedRessource__UsedQuantityAssignment_2_3_1 )
            {
             before(grammarAccess.getUsedRessourceAccess().getUsedQuantityAssignment_2_3_1()); 
            // InternalPDL.g:2498:2: ( rule__UsedRessource__UsedQuantityAssignment_2_3_1 )
            // InternalPDL.g:2498:3: rule__UsedRessource__UsedQuantityAssignment_2_3_1
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__UsedQuantityAssignment_2_3_1();

            state._fsp--;


            }

             after(grammarAccess.getUsedRessourceAccess().getUsedQuantityAssignment_2_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_2_3__1__Impl"


    // $ANTLR start "rule__UsedRessource__Group_6__0"
    // InternalPDL.g:2507:1: rule__UsedRessource__Group_6__0 : rule__UsedRessource__Group_6__0__Impl rule__UsedRessource__Group_6__1 ;
    public final void rule__UsedRessource__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2511:1: ( rule__UsedRessource__Group_6__0__Impl rule__UsedRessource__Group_6__1 )
            // InternalPDL.g:2512:2: rule__UsedRessource__Group_6__0__Impl rule__UsedRessource__Group_6__1
            {
            pushFollow(FOLLOW_24);
            rule__UsedRessource__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_6__0"


    // $ANTLR start "rule__UsedRessource__Group_6__0__Impl"
    // InternalPDL.g:2519:1: rule__UsedRessource__Group_6__0__Impl : ( ',' ) ;
    public final void rule__UsedRessource__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2523:1: ( ( ',' ) )
            // InternalPDL.g:2524:1: ( ',' )
            {
            // InternalPDL.g:2524:1: ( ',' )
            // InternalPDL.g:2525:2: ','
            {
             before(grammarAccess.getUsedRessourceAccess().getCommaKeyword_6_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getUsedRessourceAccess().getCommaKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_6__0__Impl"


    // $ANTLR start "rule__UsedRessource__Group_6__1"
    // InternalPDL.g:2534:1: rule__UsedRessource__Group_6__1 : rule__UsedRessource__Group_6__1__Impl ;
    public final void rule__UsedRessource__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2538:1: ( rule__UsedRessource__Group_6__1__Impl )
            // InternalPDL.g:2539:2: rule__UsedRessource__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__Group_6__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_6__1"


    // $ANTLR start "rule__UsedRessource__Group_6__1__Impl"
    // InternalPDL.g:2545:1: rule__UsedRessource__Group_6__1__Impl : ( ( rule__UsedRessource__RessourceAssignment_6_1 ) ) ;
    public final void rule__UsedRessource__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2549:1: ( ( ( rule__UsedRessource__RessourceAssignment_6_1 ) ) )
            // InternalPDL.g:2550:1: ( ( rule__UsedRessource__RessourceAssignment_6_1 ) )
            {
            // InternalPDL.g:2550:1: ( ( rule__UsedRessource__RessourceAssignment_6_1 ) )
            // InternalPDL.g:2551:2: ( rule__UsedRessource__RessourceAssignment_6_1 )
            {
             before(grammarAccess.getUsedRessourceAccess().getRessourceAssignment_6_1()); 
            // InternalPDL.g:2552:2: ( rule__UsedRessource__RessourceAssignment_6_1 )
            // InternalPDL.g:2552:3: rule__UsedRessource__RessourceAssignment_6_1
            {
            pushFollow(FOLLOW_2);
            rule__UsedRessource__RessourceAssignment_6_1();

            state._fsp--;


            }

             after(grammarAccess.getUsedRessourceAccess().getRessourceAssignment_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__Group_6__1__Impl"


    // $ANTLR start "rule__EInt__Group__0"
    // InternalPDL.g:2561:1: rule__EInt__Group__0 : rule__EInt__Group__0__Impl rule__EInt__Group__1 ;
    public final void rule__EInt__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2565:1: ( rule__EInt__Group__0__Impl rule__EInt__Group__1 )
            // InternalPDL.g:2566:2: rule__EInt__Group__0__Impl rule__EInt__Group__1
            {
            pushFollow(FOLLOW_25);
            rule__EInt__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EInt__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__0"


    // $ANTLR start "rule__EInt__Group__0__Impl"
    // InternalPDL.g:2573:1: rule__EInt__Group__0__Impl : ( ( '-' )? ) ;
    public final void rule__EInt__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2577:1: ( ( ( '-' )? ) )
            // InternalPDL.g:2578:1: ( ( '-' )? )
            {
            // InternalPDL.g:2578:1: ( ( '-' )? )
            // InternalPDL.g:2579:2: ( '-' )?
            {
             before(grammarAccess.getEIntAccess().getHyphenMinusKeyword_0()); 
            // InternalPDL.g:2580:2: ( '-' )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==36) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalPDL.g:2580:3: '-'
                    {
                    match(input,36,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getEIntAccess().getHyphenMinusKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__0__Impl"


    // $ANTLR start "rule__EInt__Group__1"
    // InternalPDL.g:2588:1: rule__EInt__Group__1 : rule__EInt__Group__1__Impl ;
    public final void rule__EInt__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2592:1: ( rule__EInt__Group__1__Impl )
            // InternalPDL.g:2593:2: rule__EInt__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EInt__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__1"


    // $ANTLR start "rule__EInt__Group__1__Impl"
    // InternalPDL.g:2599:1: rule__EInt__Group__1__Impl : ( RULE_INT ) ;
    public final void rule__EInt__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2603:1: ( ( RULE_INT ) )
            // InternalPDL.g:2604:1: ( RULE_INT )
            {
            // InternalPDL.g:2604:1: ( RULE_INT )
            // InternalPDL.g:2605:2: RULE_INT
            {
             before(grammarAccess.getEIntAccess().getINTTerminalRuleCall_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getEIntAccess().getINTTerminalRuleCall_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__1__Impl"


    // $ANTLR start "rule__Ressource__Group__0"
    // InternalPDL.g:2615:1: rule__Ressource__Group__0 : rule__Ressource__Group__0__Impl rule__Ressource__Group__1 ;
    public final void rule__Ressource__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2619:1: ( rule__Ressource__Group__0__Impl rule__Ressource__Group__1 )
            // InternalPDL.g:2620:2: rule__Ressource__Group__0__Impl rule__Ressource__Group__1
            {
            pushFollow(FOLLOW_24);
            rule__Ressource__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__0"


    // $ANTLR start "rule__Ressource__Group__0__Impl"
    // InternalPDL.g:2627:1: rule__Ressource__Group__0__Impl : ( () ) ;
    public final void rule__Ressource__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2631:1: ( ( () ) )
            // InternalPDL.g:2632:1: ( () )
            {
            // InternalPDL.g:2632:1: ( () )
            // InternalPDL.g:2633:2: ()
            {
             before(grammarAccess.getRessourceAccess().getRessourceAction_0()); 
            // InternalPDL.g:2634:2: ()
            // InternalPDL.g:2634:3: 
            {
            }

             after(grammarAccess.getRessourceAccess().getRessourceAction_0()); 

            }


            }

        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__0__Impl"


    // $ANTLR start "rule__Ressource__Group__1"
    // InternalPDL.g:2642:1: rule__Ressource__Group__1 : rule__Ressource__Group__1__Impl rule__Ressource__Group__2 ;
    public final void rule__Ressource__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2646:1: ( rule__Ressource__Group__1__Impl rule__Ressource__Group__2 )
            // InternalPDL.g:2647:2: rule__Ressource__Group__1__Impl rule__Ressource__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Ressource__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__1"


    // $ANTLR start "rule__Ressource__Group__1__Impl"
    // InternalPDL.g:2654:1: rule__Ressource__Group__1__Impl : ( 'Ressource' ) ;
    public final void rule__Ressource__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2658:1: ( ( 'Ressource' ) )
            // InternalPDL.g:2659:1: ( 'Ressource' )
            {
            // InternalPDL.g:2659:1: ( 'Ressource' )
            // InternalPDL.g:2660:2: 'Ressource'
            {
             before(grammarAccess.getRessourceAccess().getRessourceKeyword_1()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getRessourceAccess().getRessourceKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__1__Impl"


    // $ANTLR start "rule__Ressource__Group__2"
    // InternalPDL.g:2669:1: rule__Ressource__Group__2 : rule__Ressource__Group__2__Impl rule__Ressource__Group__3 ;
    public final void rule__Ressource__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2673:1: ( rule__Ressource__Group__2__Impl rule__Ressource__Group__3 )
            // InternalPDL.g:2674:2: rule__Ressource__Group__2__Impl rule__Ressource__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Ressource__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__2"


    // $ANTLR start "rule__Ressource__Group__2__Impl"
    // InternalPDL.g:2681:1: rule__Ressource__Group__2__Impl : ( ( rule__Ressource__NameAssignment_2 ) ) ;
    public final void rule__Ressource__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2685:1: ( ( ( rule__Ressource__NameAssignment_2 ) ) )
            // InternalPDL.g:2686:1: ( ( rule__Ressource__NameAssignment_2 ) )
            {
            // InternalPDL.g:2686:1: ( ( rule__Ressource__NameAssignment_2 ) )
            // InternalPDL.g:2687:2: ( rule__Ressource__NameAssignment_2 )
            {
             before(grammarAccess.getRessourceAccess().getNameAssignment_2()); 
            // InternalPDL.g:2688:2: ( rule__Ressource__NameAssignment_2 )
            // InternalPDL.g:2688:3: rule__Ressource__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Ressource__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRessourceAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__2__Impl"


    // $ANTLR start "rule__Ressource__Group__3"
    // InternalPDL.g:2696:1: rule__Ressource__Group__3 : rule__Ressource__Group__3__Impl rule__Ressource__Group__4 ;
    public final void rule__Ressource__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2700:1: ( rule__Ressource__Group__3__Impl rule__Ressource__Group__4 )
            // InternalPDL.g:2701:2: rule__Ressource__Group__3__Impl rule__Ressource__Group__4
            {
            pushFollow(FOLLOW_26);
            rule__Ressource__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__3"


    // $ANTLR start "rule__Ressource__Group__3__Impl"
    // InternalPDL.g:2708:1: rule__Ressource__Group__3__Impl : ( '{' ) ;
    public final void rule__Ressource__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2712:1: ( ( '{' ) )
            // InternalPDL.g:2713:1: ( '{' )
            {
            // InternalPDL.g:2713:1: ( '{' )
            // InternalPDL.g:2714:2: '{'
            {
             before(grammarAccess.getRessourceAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getRessourceAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__3__Impl"


    // $ANTLR start "rule__Ressource__Group__4"
    // InternalPDL.g:2723:1: rule__Ressource__Group__4 : rule__Ressource__Group__4__Impl rule__Ressource__Group__5 ;
    public final void rule__Ressource__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2727:1: ( rule__Ressource__Group__4__Impl rule__Ressource__Group__5 )
            // InternalPDL.g:2728:2: rule__Ressource__Group__4__Impl rule__Ressource__Group__5
            {
            pushFollow(FOLLOW_26);
            rule__Ressource__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__4"


    // $ANTLR start "rule__Ressource__Group__4__Impl"
    // InternalPDL.g:2735:1: rule__Ressource__Group__4__Impl : ( ( rule__Ressource__Group_4__0 )? ) ;
    public final void rule__Ressource__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2739:1: ( ( ( rule__Ressource__Group_4__0 )? ) )
            // InternalPDL.g:2740:1: ( ( rule__Ressource__Group_4__0 )? )
            {
            // InternalPDL.g:2740:1: ( ( rule__Ressource__Group_4__0 )? )
            // InternalPDL.g:2741:2: ( rule__Ressource__Group_4__0 )?
            {
             before(grammarAccess.getRessourceAccess().getGroup_4()); 
            // InternalPDL.g:2742:2: ( rule__Ressource__Group_4__0 )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==38) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalPDL.g:2742:3: rule__Ressource__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Ressource__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getRessourceAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__4__Impl"


    // $ANTLR start "rule__Ressource__Group__5"
    // InternalPDL.g:2750:1: rule__Ressource__Group__5 : rule__Ressource__Group__5__Impl ;
    public final void rule__Ressource__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2754:1: ( rule__Ressource__Group__5__Impl )
            // InternalPDL.g:2755:2: rule__Ressource__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Ressource__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__5"


    // $ANTLR start "rule__Ressource__Group__5__Impl"
    // InternalPDL.g:2761:1: rule__Ressource__Group__5__Impl : ( '}' ) ;
    public final void rule__Ressource__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2765:1: ( ( '}' ) )
            // InternalPDL.g:2766:1: ( '}' )
            {
            // InternalPDL.g:2766:1: ( '}' )
            // InternalPDL.g:2767:2: '}'
            {
             before(grammarAccess.getRessourceAccess().getRightCurlyBracketKeyword_5()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getRessourceAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group__5__Impl"


    // $ANTLR start "rule__Ressource__Group_4__0"
    // InternalPDL.g:2777:1: rule__Ressource__Group_4__0 : rule__Ressource__Group_4__0__Impl rule__Ressource__Group_4__1 ;
    public final void rule__Ressource__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2781:1: ( rule__Ressource__Group_4__0__Impl rule__Ressource__Group_4__1 )
            // InternalPDL.g:2782:2: rule__Ressource__Group_4__0__Impl rule__Ressource__Group_4__1
            {
            pushFollow(FOLLOW_5);
            rule__Ressource__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__0"


    // $ANTLR start "rule__Ressource__Group_4__0__Impl"
    // InternalPDL.g:2789:1: rule__Ressource__Group_4__0__Impl : ( 'quantity' ) ;
    public final void rule__Ressource__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2793:1: ( ( 'quantity' ) )
            // InternalPDL.g:2794:1: ( 'quantity' )
            {
            // InternalPDL.g:2794:1: ( 'quantity' )
            // InternalPDL.g:2795:2: 'quantity'
            {
             before(grammarAccess.getRessourceAccess().getQuantityKeyword_4_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getRessourceAccess().getQuantityKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__0__Impl"


    // $ANTLR start "rule__Ressource__Group_4__1"
    // InternalPDL.g:2804:1: rule__Ressource__Group_4__1 : rule__Ressource__Group_4__1__Impl rule__Ressource__Group_4__2 ;
    public final void rule__Ressource__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2808:1: ( rule__Ressource__Group_4__1__Impl rule__Ressource__Group_4__2 )
            // InternalPDL.g:2809:2: rule__Ressource__Group_4__1__Impl rule__Ressource__Group_4__2
            {
            pushFollow(FOLLOW_25);
            rule__Ressource__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__1"


    // $ANTLR start "rule__Ressource__Group_4__1__Impl"
    // InternalPDL.g:2816:1: rule__Ressource__Group_4__1__Impl : ( '{' ) ;
    public final void rule__Ressource__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2820:1: ( ( '{' ) )
            // InternalPDL.g:2821:1: ( '{' )
            {
            // InternalPDL.g:2821:1: ( '{' )
            // InternalPDL.g:2822:2: '{'
            {
             before(grammarAccess.getRessourceAccess().getLeftCurlyBracketKeyword_4_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getRessourceAccess().getLeftCurlyBracketKeyword_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__1__Impl"


    // $ANTLR start "rule__Ressource__Group_4__2"
    // InternalPDL.g:2831:1: rule__Ressource__Group_4__2 : rule__Ressource__Group_4__2__Impl rule__Ressource__Group_4__3 ;
    public final void rule__Ressource__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2835:1: ( rule__Ressource__Group_4__2__Impl rule__Ressource__Group_4__3 )
            // InternalPDL.g:2836:2: rule__Ressource__Group_4__2__Impl rule__Ressource__Group_4__3
            {
            pushFollow(FOLLOW_8);
            rule__Ressource__Group_4__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group_4__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__2"


    // $ANTLR start "rule__Ressource__Group_4__2__Impl"
    // InternalPDL.g:2843:1: rule__Ressource__Group_4__2__Impl : ( ( rule__Ressource__QuantityAssignment_4_2 ) ) ;
    public final void rule__Ressource__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2847:1: ( ( ( rule__Ressource__QuantityAssignment_4_2 ) ) )
            // InternalPDL.g:2848:1: ( ( rule__Ressource__QuantityAssignment_4_2 ) )
            {
            // InternalPDL.g:2848:1: ( ( rule__Ressource__QuantityAssignment_4_2 ) )
            // InternalPDL.g:2849:2: ( rule__Ressource__QuantityAssignment_4_2 )
            {
             before(grammarAccess.getRessourceAccess().getQuantityAssignment_4_2()); 
            // InternalPDL.g:2850:2: ( rule__Ressource__QuantityAssignment_4_2 )
            // InternalPDL.g:2850:3: rule__Ressource__QuantityAssignment_4_2
            {
            pushFollow(FOLLOW_2);
            rule__Ressource__QuantityAssignment_4_2();

            state._fsp--;


            }

             after(grammarAccess.getRessourceAccess().getQuantityAssignment_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__2__Impl"


    // $ANTLR start "rule__Ressource__Group_4__3"
    // InternalPDL.g:2858:1: rule__Ressource__Group_4__3 : rule__Ressource__Group_4__3__Impl rule__Ressource__Group_4__4 ;
    public final void rule__Ressource__Group_4__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2862:1: ( rule__Ressource__Group_4__3__Impl rule__Ressource__Group_4__4 )
            // InternalPDL.g:2863:2: rule__Ressource__Group_4__3__Impl rule__Ressource__Group_4__4
            {
            pushFollow(FOLLOW_8);
            rule__Ressource__Group_4__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group_4__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__3"


    // $ANTLR start "rule__Ressource__Group_4__3__Impl"
    // InternalPDL.g:2870:1: rule__Ressource__Group_4__3__Impl : ( ( rule__Ressource__Group_4_3__0 )* ) ;
    public final void rule__Ressource__Group_4__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2874:1: ( ( ( rule__Ressource__Group_4_3__0 )* ) )
            // InternalPDL.g:2875:1: ( ( rule__Ressource__Group_4_3__0 )* )
            {
            // InternalPDL.g:2875:1: ( ( rule__Ressource__Group_4_3__0 )* )
            // InternalPDL.g:2876:2: ( rule__Ressource__Group_4_3__0 )*
            {
             before(grammarAccess.getRessourceAccess().getGroup_4_3()); 
            // InternalPDL.g:2877:2: ( rule__Ressource__Group_4_3__0 )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==19) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalPDL.g:2877:3: rule__Ressource__Group_4_3__0
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__Ressource__Group_4_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

             after(grammarAccess.getRessourceAccess().getGroup_4_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__3__Impl"


    // $ANTLR start "rule__Ressource__Group_4__4"
    // InternalPDL.g:2885:1: rule__Ressource__Group_4__4 : rule__Ressource__Group_4__4__Impl ;
    public final void rule__Ressource__Group_4__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2889:1: ( rule__Ressource__Group_4__4__Impl )
            // InternalPDL.g:2890:2: rule__Ressource__Group_4__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Ressource__Group_4__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__4"


    // $ANTLR start "rule__Ressource__Group_4__4__Impl"
    // InternalPDL.g:2896:1: rule__Ressource__Group_4__4__Impl : ( '}' ) ;
    public final void rule__Ressource__Group_4__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2900:1: ( ( '}' ) )
            // InternalPDL.g:2901:1: ( '}' )
            {
            // InternalPDL.g:2901:1: ( '}' )
            // InternalPDL.g:2902:2: '}'
            {
             before(grammarAccess.getRessourceAccess().getRightCurlyBracketKeyword_4_4()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getRessourceAccess().getRightCurlyBracketKeyword_4_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4__4__Impl"


    // $ANTLR start "rule__Ressource__Group_4_3__0"
    // InternalPDL.g:2912:1: rule__Ressource__Group_4_3__0 : rule__Ressource__Group_4_3__0__Impl rule__Ressource__Group_4_3__1 ;
    public final void rule__Ressource__Group_4_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2916:1: ( rule__Ressource__Group_4_3__0__Impl rule__Ressource__Group_4_3__1 )
            // InternalPDL.g:2917:2: rule__Ressource__Group_4_3__0__Impl rule__Ressource__Group_4_3__1
            {
            pushFollow(FOLLOW_25);
            rule__Ressource__Group_4_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ressource__Group_4_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4_3__0"


    // $ANTLR start "rule__Ressource__Group_4_3__0__Impl"
    // InternalPDL.g:2924:1: rule__Ressource__Group_4_3__0__Impl : ( ',' ) ;
    public final void rule__Ressource__Group_4_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2928:1: ( ( ',' ) )
            // InternalPDL.g:2929:1: ( ',' )
            {
            // InternalPDL.g:2929:1: ( ',' )
            // InternalPDL.g:2930:2: ','
            {
             before(grammarAccess.getRessourceAccess().getCommaKeyword_4_3_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getRessourceAccess().getCommaKeyword_4_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4_3__0__Impl"


    // $ANTLR start "rule__Ressource__Group_4_3__1"
    // InternalPDL.g:2939:1: rule__Ressource__Group_4_3__1 : rule__Ressource__Group_4_3__1__Impl ;
    public final void rule__Ressource__Group_4_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2943:1: ( rule__Ressource__Group_4_3__1__Impl )
            // InternalPDL.g:2944:2: rule__Ressource__Group_4_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Ressource__Group_4_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4_3__1"


    // $ANTLR start "rule__Ressource__Group_4_3__1__Impl"
    // InternalPDL.g:2950:1: rule__Ressource__Group_4_3__1__Impl : ( ( rule__Ressource__QuantityAssignment_4_3_1 ) ) ;
    public final void rule__Ressource__Group_4_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2954:1: ( ( ( rule__Ressource__QuantityAssignment_4_3_1 ) ) )
            // InternalPDL.g:2955:1: ( ( rule__Ressource__QuantityAssignment_4_3_1 ) )
            {
            // InternalPDL.g:2955:1: ( ( rule__Ressource__QuantityAssignment_4_3_1 ) )
            // InternalPDL.g:2956:2: ( rule__Ressource__QuantityAssignment_4_3_1 )
            {
             before(grammarAccess.getRessourceAccess().getQuantityAssignment_4_3_1()); 
            // InternalPDL.g:2957:2: ( rule__Ressource__QuantityAssignment_4_3_1 )
            // InternalPDL.g:2957:3: rule__Ressource__QuantityAssignment_4_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Ressource__QuantityAssignment_4_3_1();

            state._fsp--;


            }

             after(grammarAccess.getRessourceAccess().getQuantityAssignment_4_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__Group_4_3__1__Impl"


    // $ANTLR start "rule__Process__NameAssignment_2"
    // InternalPDL.g:2966:1: rule__Process__NameAssignment_2 : ( ruleEString ) ;
    public final void rule__Process__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2970:1: ( ( ruleEString ) )
            // InternalPDL.g:2971:2: ( ruleEString )
            {
            // InternalPDL.g:2971:2: ( ruleEString )
            // InternalPDL.g:2972:3: ruleEString
            {
             before(grammarAccess.getProcessAccess().getNameEStringParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getProcessAccess().getNameEStringParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__NameAssignment_2"


    // $ANTLR start "rule__Process__ProcessElementsAssignment_4_2"
    // InternalPDL.g:2981:1: rule__Process__ProcessElementsAssignment_4_2 : ( ruleProcessElement ) ;
    public final void rule__Process__ProcessElementsAssignment_4_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:2985:1: ( ( ruleProcessElement ) )
            // InternalPDL.g:2986:2: ( ruleProcessElement )
            {
            // InternalPDL.g:2986:2: ( ruleProcessElement )
            // InternalPDL.g:2987:3: ruleProcessElement
            {
             before(grammarAccess.getProcessAccess().getProcessElementsProcessElementParserRuleCall_4_2_0()); 
            pushFollow(FOLLOW_2);
            ruleProcessElement();

            state._fsp--;

             after(grammarAccess.getProcessAccess().getProcessElementsProcessElementParserRuleCall_4_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__ProcessElementsAssignment_4_2"


    // $ANTLR start "rule__Process__ProcessElementsAssignment_4_3_1"
    // InternalPDL.g:2996:1: rule__Process__ProcessElementsAssignment_4_3_1 : ( ruleProcessElement ) ;
    public final void rule__Process__ProcessElementsAssignment_4_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3000:1: ( ( ruleProcessElement ) )
            // InternalPDL.g:3001:2: ( ruleProcessElement )
            {
            // InternalPDL.g:3001:2: ( ruleProcessElement )
            // InternalPDL.g:3002:3: ruleProcessElement
            {
             before(grammarAccess.getProcessAccess().getProcessElementsProcessElementParserRuleCall_4_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleProcessElement();

            state._fsp--;

             after(grammarAccess.getProcessAccess().getProcessElementsProcessElementParserRuleCall_4_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Process__ProcessElementsAssignment_4_3_1"


    // $ANTLR start "rule__WorkDefinition__NameAssignment_2"
    // InternalPDL.g:3011:1: rule__WorkDefinition__NameAssignment_2 : ( ruleEString ) ;
    public final void rule__WorkDefinition__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3015:1: ( ( ruleEString ) )
            // InternalPDL.g:3016:2: ( ruleEString )
            {
            // InternalPDL.g:3016:2: ( ruleEString )
            // InternalPDL.g:3017:3: ruleEString
            {
             before(grammarAccess.getWorkDefinitionAccess().getNameEStringParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getWorkDefinitionAccess().getNameEStringParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__NameAssignment_2"


    // $ANTLR start "rule__WorkDefinition__LinksToPredecessorsAssignment_4_2"
    // InternalPDL.g:3026:1: rule__WorkDefinition__LinksToPredecessorsAssignment_4_2 : ( ( ruleEString ) ) ;
    public final void rule__WorkDefinition__LinksToPredecessorsAssignment_4_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3030:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3031:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3031:2: ( ( ruleEString ) )
            // InternalPDL.g:3032:3: ( ruleEString )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceCrossReference_4_2_0()); 
            // InternalPDL.g:3033:3: ( ruleEString )
            // InternalPDL.g:3034:4: ruleEString
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceEStringParserRuleCall_4_2_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceEStringParserRuleCall_4_2_0_1()); 

            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceCrossReference_4_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__LinksToPredecessorsAssignment_4_2"


    // $ANTLR start "rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1"
    // InternalPDL.g:3045:1: rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1 : ( ( ruleEString ) ) ;
    public final void rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3049:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3050:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3050:2: ( ( ruleEString ) )
            // InternalPDL.g:3051:3: ( ruleEString )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceCrossReference_4_3_1_0()); 
            // InternalPDL.g:3052:3: ( ruleEString )
            // InternalPDL.g:3053:4: ruleEString
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceEStringParserRuleCall_4_3_1_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceEStringParserRuleCall_4_3_1_0_1()); 

            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToPredecessorsWorkSequenceCrossReference_4_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__LinksToPredecessorsAssignment_4_3_1"


    // $ANTLR start "rule__WorkDefinition__LinksToSuccessorsAssignment_5_2"
    // InternalPDL.g:3064:1: rule__WorkDefinition__LinksToSuccessorsAssignment_5_2 : ( ( ruleEString ) ) ;
    public final void rule__WorkDefinition__LinksToSuccessorsAssignment_5_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3068:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3069:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3069:2: ( ( ruleEString ) )
            // InternalPDL.g:3070:3: ( ruleEString )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceCrossReference_5_2_0()); 
            // InternalPDL.g:3071:3: ( ruleEString )
            // InternalPDL.g:3072:4: ruleEString
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceEStringParserRuleCall_5_2_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceEStringParserRuleCall_5_2_0_1()); 

            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceCrossReference_5_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__LinksToSuccessorsAssignment_5_2"


    // $ANTLR start "rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1"
    // InternalPDL.g:3083:1: rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1 : ( ( ruleEString ) ) ;
    public final void rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3087:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3088:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3088:2: ( ( ruleEString ) )
            // InternalPDL.g:3089:3: ( ruleEString )
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceCrossReference_5_3_1_0()); 
            // InternalPDL.g:3090:3: ( ruleEString )
            // InternalPDL.g:3091:4: ruleEString
            {
             before(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceEStringParserRuleCall_5_3_1_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceEStringParserRuleCall_5_3_1_0_1()); 

            }

             after(grammarAccess.getWorkDefinitionAccess().getLinksToSuccessorsWorkSequenceCrossReference_5_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkDefinition__LinksToSuccessorsAssignment_5_3_1"


    // $ANTLR start "rule__WorkSequence__LinkTypeAssignment_3"
    // InternalPDL.g:3102:1: rule__WorkSequence__LinkTypeAssignment_3 : ( ruleWorkSequenceType ) ;
    public final void rule__WorkSequence__LinkTypeAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3106:1: ( ( ruleWorkSequenceType ) )
            // InternalPDL.g:3107:2: ( ruleWorkSequenceType )
            {
            // InternalPDL.g:3107:2: ( ruleWorkSequenceType )
            // InternalPDL.g:3108:3: ruleWorkSequenceType
            {
             before(grammarAccess.getWorkSequenceAccess().getLinkTypeWorkSequenceTypeEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleWorkSequenceType();

            state._fsp--;

             after(grammarAccess.getWorkSequenceAccess().getLinkTypeWorkSequenceTypeEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__LinkTypeAssignment_3"


    // $ANTLR start "rule__WorkSequence__PredecessorAssignment_5"
    // InternalPDL.g:3117:1: rule__WorkSequence__PredecessorAssignment_5 : ( ( ruleEString ) ) ;
    public final void rule__WorkSequence__PredecessorAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3121:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3122:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3122:2: ( ( ruleEString ) )
            // InternalPDL.g:3123:3: ( ruleEString )
            {
             before(grammarAccess.getWorkSequenceAccess().getPredecessorWorkDefinitionCrossReference_5_0()); 
            // InternalPDL.g:3124:3: ( ruleEString )
            // InternalPDL.g:3125:4: ruleEString
            {
             before(grammarAccess.getWorkSequenceAccess().getPredecessorWorkDefinitionEStringParserRuleCall_5_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getWorkSequenceAccess().getPredecessorWorkDefinitionEStringParserRuleCall_5_0_1()); 

            }

             after(grammarAccess.getWorkSequenceAccess().getPredecessorWorkDefinitionCrossReference_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__PredecessorAssignment_5"


    // $ANTLR start "rule__WorkSequence__SuccessorAssignment_7"
    // InternalPDL.g:3136:1: rule__WorkSequence__SuccessorAssignment_7 : ( ( ruleEString ) ) ;
    public final void rule__WorkSequence__SuccessorAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3140:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3141:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3141:2: ( ( ruleEString ) )
            // InternalPDL.g:3142:3: ( ruleEString )
            {
             before(grammarAccess.getWorkSequenceAccess().getSuccessorWorkDefinitionCrossReference_7_0()); 
            // InternalPDL.g:3143:3: ( ruleEString )
            // InternalPDL.g:3144:4: ruleEString
            {
             before(grammarAccess.getWorkSequenceAccess().getSuccessorWorkDefinitionEStringParserRuleCall_7_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getWorkSequenceAccess().getSuccessorWorkDefinitionEStringParserRuleCall_7_0_1()); 

            }

             after(grammarAccess.getWorkSequenceAccess().getSuccessorWorkDefinitionCrossReference_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__SuccessorAssignment_7"


    // $ANTLR start "rule__WorkSequence__UsedressourceAssignment_10"
    // InternalPDL.g:3155:1: rule__WorkSequence__UsedressourceAssignment_10 : ( ruleUsedRessource ) ;
    public final void rule__WorkSequence__UsedressourceAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3159:1: ( ( ruleUsedRessource ) )
            // InternalPDL.g:3160:2: ( ruleUsedRessource )
            {
            // InternalPDL.g:3160:2: ( ruleUsedRessource )
            // InternalPDL.g:3161:3: ruleUsedRessource
            {
             before(grammarAccess.getWorkSequenceAccess().getUsedressourceUsedRessourceParserRuleCall_10_0()); 
            pushFollow(FOLLOW_2);
            ruleUsedRessource();

            state._fsp--;

             after(grammarAccess.getWorkSequenceAccess().getUsedressourceUsedRessourceParserRuleCall_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__UsedressourceAssignment_10"


    // $ANTLR start "rule__WorkSequence__UsedressourceAssignment_11_1"
    // InternalPDL.g:3170:1: rule__WorkSequence__UsedressourceAssignment_11_1 : ( ruleUsedRessource ) ;
    public final void rule__WorkSequence__UsedressourceAssignment_11_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3174:1: ( ( ruleUsedRessource ) )
            // InternalPDL.g:3175:2: ( ruleUsedRessource )
            {
            // InternalPDL.g:3175:2: ( ruleUsedRessource )
            // InternalPDL.g:3176:3: ruleUsedRessource
            {
             before(grammarAccess.getWorkSequenceAccess().getUsedressourceUsedRessourceParserRuleCall_11_1_0()); 
            pushFollow(FOLLOW_2);
            ruleUsedRessource();

            state._fsp--;

             after(grammarAccess.getWorkSequenceAccess().getUsedressourceUsedRessourceParserRuleCall_11_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkSequence__UsedressourceAssignment_11_1"


    // $ANTLR start "rule__Guidance__TextAssignment_3"
    // InternalPDL.g:3185:1: rule__Guidance__TextAssignment_3 : ( ruleEString ) ;
    public final void rule__Guidance__TextAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3189:1: ( ( ruleEString ) )
            // InternalPDL.g:3190:2: ( ruleEString )
            {
            // InternalPDL.g:3190:2: ( ruleEString )
            // InternalPDL.g:3191:3: ruleEString
            {
             before(grammarAccess.getGuidanceAccess().getTextEStringParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getGuidanceAccess().getTextEStringParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__TextAssignment_3"


    // $ANTLR start "rule__Guidance__ElementAssignment_4_2"
    // InternalPDL.g:3200:1: rule__Guidance__ElementAssignment_4_2 : ( ( ruleEString ) ) ;
    public final void rule__Guidance__ElementAssignment_4_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3204:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3205:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3205:2: ( ( ruleEString ) )
            // InternalPDL.g:3206:3: ( ruleEString )
            {
             before(grammarAccess.getGuidanceAccess().getElementProcessElementCrossReference_4_2_0()); 
            // InternalPDL.g:3207:3: ( ruleEString )
            // InternalPDL.g:3208:4: ruleEString
            {
             before(grammarAccess.getGuidanceAccess().getElementProcessElementEStringParserRuleCall_4_2_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getGuidanceAccess().getElementProcessElementEStringParserRuleCall_4_2_0_1()); 

            }

             after(grammarAccess.getGuidanceAccess().getElementProcessElementCrossReference_4_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__ElementAssignment_4_2"


    // $ANTLR start "rule__Guidance__ElementAssignment_4_3_1"
    // InternalPDL.g:3219:1: rule__Guidance__ElementAssignment_4_3_1 : ( ( ruleEString ) ) ;
    public final void rule__Guidance__ElementAssignment_4_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3223:1: ( ( ( ruleEString ) ) )
            // InternalPDL.g:3224:2: ( ( ruleEString ) )
            {
            // InternalPDL.g:3224:2: ( ( ruleEString ) )
            // InternalPDL.g:3225:3: ( ruleEString )
            {
             before(grammarAccess.getGuidanceAccess().getElementProcessElementCrossReference_4_3_1_0()); 
            // InternalPDL.g:3226:3: ( ruleEString )
            // InternalPDL.g:3227:4: ruleEString
            {
             before(grammarAccess.getGuidanceAccess().getElementProcessElementEStringParserRuleCall_4_3_1_0_1()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getGuidanceAccess().getElementProcessElementEStringParserRuleCall_4_3_1_0_1()); 

            }

             after(grammarAccess.getGuidanceAccess().getElementProcessElementCrossReference_4_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Guidance__ElementAssignment_4_3_1"


    // $ANTLR start "rule__UsedRessource__UsedQuantityAssignment_2_2"
    // InternalPDL.g:3238:1: rule__UsedRessource__UsedQuantityAssignment_2_2 : ( ruleEInt ) ;
    public final void rule__UsedRessource__UsedQuantityAssignment_2_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3242:1: ( ( ruleEInt ) )
            // InternalPDL.g:3243:2: ( ruleEInt )
            {
            // InternalPDL.g:3243:2: ( ruleEInt )
            // InternalPDL.g:3244:3: ruleEInt
            {
             before(grammarAccess.getUsedRessourceAccess().getUsedQuantityEIntParserRuleCall_2_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getUsedRessourceAccess().getUsedQuantityEIntParserRuleCall_2_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__UsedQuantityAssignment_2_2"


    // $ANTLR start "rule__UsedRessource__UsedQuantityAssignment_2_3_1"
    // InternalPDL.g:3253:1: rule__UsedRessource__UsedQuantityAssignment_2_3_1 : ( ruleEInt ) ;
    public final void rule__UsedRessource__UsedQuantityAssignment_2_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3257:1: ( ( ruleEInt ) )
            // InternalPDL.g:3258:2: ( ruleEInt )
            {
            // InternalPDL.g:3258:2: ( ruleEInt )
            // InternalPDL.g:3259:3: ruleEInt
            {
             before(grammarAccess.getUsedRessourceAccess().getUsedQuantityEIntParserRuleCall_2_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getUsedRessourceAccess().getUsedQuantityEIntParserRuleCall_2_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__UsedQuantityAssignment_2_3_1"


    // $ANTLR start "rule__UsedRessource__RessourceAssignment_5"
    // InternalPDL.g:3268:1: rule__UsedRessource__RessourceAssignment_5 : ( ruleRessource ) ;
    public final void rule__UsedRessource__RessourceAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3272:1: ( ( ruleRessource ) )
            // InternalPDL.g:3273:2: ( ruleRessource )
            {
            // InternalPDL.g:3273:2: ( ruleRessource )
            // InternalPDL.g:3274:3: ruleRessource
            {
             before(grammarAccess.getUsedRessourceAccess().getRessourceRessourceParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleRessource();

            state._fsp--;

             after(grammarAccess.getUsedRessourceAccess().getRessourceRessourceParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__RessourceAssignment_5"


    // $ANTLR start "rule__UsedRessource__RessourceAssignment_6_1"
    // InternalPDL.g:3283:1: rule__UsedRessource__RessourceAssignment_6_1 : ( ruleRessource ) ;
    public final void rule__UsedRessource__RessourceAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3287:1: ( ( ruleRessource ) )
            // InternalPDL.g:3288:2: ( ruleRessource )
            {
            // InternalPDL.g:3288:2: ( ruleRessource )
            // InternalPDL.g:3289:3: ruleRessource
            {
             before(grammarAccess.getUsedRessourceAccess().getRessourceRessourceParserRuleCall_6_1_0()); 
            pushFollow(FOLLOW_2);
            ruleRessource();

            state._fsp--;

             after(grammarAccess.getUsedRessourceAccess().getRessourceRessourceParserRuleCall_6_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UsedRessource__RessourceAssignment_6_1"


    // $ANTLR start "rule__Ressource__NameAssignment_2"
    // InternalPDL.g:3298:1: rule__Ressource__NameAssignment_2 : ( ruleEString ) ;
    public final void rule__Ressource__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3302:1: ( ( ruleEString ) )
            // InternalPDL.g:3303:2: ( ruleEString )
            {
            // InternalPDL.g:3303:2: ( ruleEString )
            // InternalPDL.g:3304:3: ruleEString
            {
             before(grammarAccess.getRessourceAccess().getNameEStringParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;

             after(grammarAccess.getRessourceAccess().getNameEStringParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__NameAssignment_2"


    // $ANTLR start "rule__Ressource__QuantityAssignment_4_2"
    // InternalPDL.g:3313:1: rule__Ressource__QuantityAssignment_4_2 : ( ruleEInt ) ;
    public final void rule__Ressource__QuantityAssignment_4_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3317:1: ( ( ruleEInt ) )
            // InternalPDL.g:3318:2: ( ruleEInt )
            {
            // InternalPDL.g:3318:2: ( ruleEInt )
            // InternalPDL.g:3319:3: ruleEInt
            {
             before(grammarAccess.getRessourceAccess().getQuantityEIntParserRuleCall_4_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getRessourceAccess().getQuantityEIntParserRuleCall_4_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__QuantityAssignment_4_2"


    // $ANTLR start "rule__Ressource__QuantityAssignment_4_3_1"
    // InternalPDL.g:3328:1: rule__Ressource__QuantityAssignment_4_3_1 : ( ruleEInt ) ;
    public final void rule__Ressource__QuantityAssignment_4_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalPDL.g:3332:1: ( ( ruleEInt ) )
            // InternalPDL.g:3333:2: ( ruleEInt )
            {
            // InternalPDL.g:3333:2: ( ruleEInt )
            // InternalPDL.g:3334:3: ruleEInt
            {
             before(grammarAccess.getRessourceAccess().getQuantityEIntParserRuleCall_4_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getRessourceAccess().getQuantityEIntParserRuleCall_4_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ressource__QuantityAssignment_4_3_1"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000060000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000042100000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x00000000000A0000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000001220000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000880000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000007800L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000100020000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000C00000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000001000000040L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000004000020000L});

}