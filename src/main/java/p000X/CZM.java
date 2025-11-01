package p000X;

/* loaded from: classes6.dex */
public final class CZM {
    public long A00;
    public C2ON A01;
    public CK0 A02;
    public C40956JZl A03;
    public Boolean A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public C0WF A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZM) {
                CZM czm = (CZM) obj;
                if (this.A00 != czm.A00 || !C24750yX.areEqual(this.A0D, czm.A0D) || !C24750yX.areEqual(this.A0F, czm.A0F) || !C24750yX.areEqual(this.A0C, czm.A0C) || !C24750yX.areEqual(this.A09, czm.A09) || !C24750yX.areEqual(this.A06, czm.A06) || !C24750yX.areEqual(this.A03, czm.A03) || !C24750yX.areEqual(this.A0G, czm.A0G) || this.A02 != czm.A02 || this.A0H != czm.A0H || !C24750yX.areEqual(this.A0E, czm.A0E) || this.A0L != czm.A0L || this.A0J != czm.A0J || this.A0K != czm.A0K || !C24750yX.areEqual(this.A0A, czm.A0A) || this.A0I != czm.A0I || this.A0M != czm.A0M || this.A01 != czm.A01 || this.A0N != czm.A0N || !C24750yX.areEqual(this.A05, czm.A05) || !C24750yX.areEqual(this.A04, czm.A04) || !C24750yX.areEqual(this.A0B, czm.A0B) || this.A0O != czm.A0O || !C24750yX.areEqual(this.A07, czm.A07) || !C24750yX.areEqual(this.A08, czm.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01((((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A0G, AnonymousClass002.A03(this.A03, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A0C, AnonymousClass001.A04(this.A0F, AnonymousClass001.A04(this.A0D, AbstractC22358AkJ.A03(this.A00))))))))), this.A0H) + C18P.A05(this.A0E)) * 31, this.A0L), this.A0J), this.A0K) + C18P.A05(this.A0A)) * 31, this.A0I), this.A0M)), this.A0N) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A0B)) * 31 * 31, this.A0O) + C18P.A05(this.A07)) * 31) + AbstractC93734aB.A04(this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceCardParams(metaAiId=");
        sbA0k.append(this.A00);
        sbA0k.append(", referrerSurfaceEntryPoint=");
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC93724aA.A00(547));
        sbA0k.append(this.A0F);
        sbA0k.append(AbstractC93724aA.A00(532));
        sbA0k.append(this.A0C);
        sbA0k.append(", creationSessionId=");
        sbA0k.append(this.A09);
        sbA0k.append(AbstractC36434HSp.A00(142));
        sbA0k.append(this.A06);
        sbA0k.append(", uiConfig=");
        sbA0k.append(this.A03);
        sbA0k.append(", slideOffsetStateFlow=");
        sbA0k.append(this.A0G);
        sbA0k.append(", initialVoiceState=");
        sbA0k.append(this.A02);
        sbA0k.append(", delegateConnectionOnInvisible=");
        sbA0k.append(this.A0H);
        sbA0k.append(", referrerSurfaceEntryPointMetaData=");
        sbA0k.append(this.A0E);
        sbA0k.append(", enableForegroundService=");
        sbA0k.append(this.A0L);
        sbA0k.append(", enableContextualAwareness=");
        sbA0k.append(this.A0J);
        sbA0k.append(", enableFeedContextualAwareness=");
        sbA0k.append(this.A0K);
        sbA0k.append(", proactiveVoicePrompt=");
        sbA0k.append(this.A0A);
        sbA0k.append(", disconnectOnPause=");
        sbA0k.append(this.A0I);
        sbA0k.append(", endSessionOnMicAccessLoss=");
        sbA0k.append(this.A0M);
        sbA0k.append(", aIAgentEntryPoint=");
        sbA0k.append(this.A01);
        sbA0k.append(", startWithVideo=");
        sbA0k.append(this.A0N);
        sbA0k.append(", bizAgentAdId=");
        sbA0k.append(this.A05);
        sbA0k.append(", isAutoStart=");
        sbA0k.append(this.A04);
        sbA0k.append(", profilePictureUrl=");
        sbA0k.append(this.A0B);
        sbA0k.append(AbstractC36434HSp.A00(161));
        sbA0k.append((Object) null);
        sbA0k.append(AbstractC93724aA.A00(544));
        sbA0k.append(this.A0O);
        sbA0k.append(", convoStarterPrompt=");
        sbA0k.append(this.A07);
        sbA0k.append(", convoStarterPromptId=");
        return AbstractC22360AkL.A0t(this.A08, sbA0k);
    }
}
