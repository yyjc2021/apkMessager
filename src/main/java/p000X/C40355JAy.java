package p000X;

/* renamed from: X.JAy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40355JAy {
    public int A00;
    public J9J A01;
    public JAR A02;
    public String A03;
    public String A04;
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
    public InterfaceC60216UDy A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40355JAy) {
                C40355JAy c40355JAy = (C40355JAy) obj;
                if (!C24750yX.areEqual(this.A07, c40355JAy.A07) || !C24750yX.areEqual(this.A06, c40355JAy.A06) || !C24750yX.areEqual(this.A0B, c40355JAy.A0B) || this.A0H != c40355JAy.A0H || this.A00 != c40355JAy.A00 || this.A0K != c40355JAy.A0K || !C24750yX.areEqual(this.A02, c40355JAy.A02) || !C24750yX.areEqual(this.A09, c40355JAy.A09) || !C24750yX.areEqual(this.A0A, c40355JAy.A0A) || !C24750yX.areEqual(this.A05, c40355JAy.A05) || !C24750yX.areEqual(this.A03, c40355JAy.A03) || !C24750yX.areEqual(this.A04, c40355JAy.A04) || !C24750yX.areEqual(this.A0C, c40355JAy.A0C) || this.A0I != c40355JAy.A0I || this.A0G != c40355JAy.A0G || !C24750yX.areEqual(this.A01, c40355JAy.A01) || !C24750yX.areEqual(this.A0E, c40355JAy.A0E) || !C24750yX.areEqual(this.A08, c40355JAy.A08) || !C24750yX.areEqual(this.A0F, c40355JAy.A0F) || !C24750yX.areEqual(this.A0D, c40355JAy.A0D) || this.A0J != c40355JAy.A0J) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC36435HSq.A0C((((((((AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((AnonymousClass001.A04(this.A09, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01((AbstractC56782gY.A01(AnonymousClass001.A04(this.A0B, AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A07))), this.A0H) + this.A00) * 31, this.A0K))) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A0C)) * 31, this.A0I), this.A0G) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A0F)) * 31, C18P.A05(this.A0D)), this.A0J);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiPersona(id=");
        sbA0k.append(this.A07);
        sbA0k.append(", conversationBotId=");
        sbA0k.append(this.A06);
        sbA0k.append(", publishedVersionId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isMetaCreated=");
        sbA0k.append(this.A0H);
        sbA0k.append(", socialMessagesCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", isVerified=");
        sbA0k.append(this.A0K);
        sbA0k.append(", personaCreator=");
        sbA0k.append(this.A02);
        sbA0k.append(", name=");
        sbA0k.append(this.A09);
        sbA0k.append(", profileImageUrl=");
        sbA0k.append(this.A0A);
        sbA0k.append(AbstractC22351AkC.A00(88));
        sbA0k.append(this.A05);
        sbA0k.append(", animatedBackgroundImageUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", animatedForegroundImageUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", tagline=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isParody=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isEmbodimentEnabled=");
        sbA0k.append(this.A0G);
        sbA0k.append(", msgrMessagingData=");
        sbA0k.append(this.A01);
        sbA0k.append(", yourAiStatus=");
        sbA0k.append(this.A0E);
        sbA0k.append(", lastMessage=");
        sbA0k.append(this.A08);
        sbA0k.append(", textColorGradientList=");
        sbA0k.append(this.A0F);
        sbA0k.append(", videoIntroSourceImageUri=");
        sbA0k.append(this.A0D);
        AbstractC36440HSv.A1S(sbA0k, ", embodimentSourceImageUri=");
        sbA0k.append(", isPosingAsProfessional=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0J);
    }
}
