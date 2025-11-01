package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifLoggingEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZ3 implements InterfaceC164527mK {
    public InterfaceC30104E8q A00;
    public HashSet A01;
    public boolean A02;

    public static final CO5 A00(C5VY c5vy) {
        switch (c5vy.ordinal()) {
            case 2:
                return CO5.A0A;
            case 12:
                return CO5.A0B;
            case 46:
                return CO5.A0D;
            case 47:
                return CO5.A07;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return CO5.A08;
            case 49:
                return CO5.A09;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return CO5.A05;
            case 51:
                return CO5.A0C;
            case 52:
                return CO5.A06;
            default:
                return CO5.A0Q;
        }
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(GifLoggingEvent.class);
        this.A01 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "OpenGifLoggerPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0143  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        EnumC77263iL enumC77263iLA00;
        EnumC77263iL enumC77263iL;
        EnumC77263iL enumC77263iL2;
        C5VY c5vy;
        C62112rg c62112rgA0A;
        String str;
        EnumC77263iL enumC77263iLA002;
        InterfaceC12540aG interfaceC12540aGA03;
        int i;
        if (composerEvent instanceof GifLoggingEvent) {
            if (!this.A02) {
                this.A02 = true;
            }
            GifLoggingEvent gifLoggingEvent = (GifLoggingEvent) composerEvent;
            InterfaceC30104E8q interfaceC30104E8q = this.A00;
            AbstractC93764aE.A13(c137236bs, gifLoggingEvent, interfaceC30104E8q);
            ThreadKey threadKeyBIw = interfaceC30104E8q.BIw();
            if (threadKeyBIw == null || (enumC77263iLA00 = AbstractC77253iK.A00(threadKeyBIw)) == (enumC77263iL = EnumC77263iL.A03) || enumC77263iLA00 == (enumC77263iL2 = EnumC77263iL.A02)) {
                return;
            }
            JLY jly = (JLY) AbstractC272018e.A05(115346);
            switch (gifLoggingEvent.A02.ordinal()) {
                case 1:
                    c5vy = C5VY.A09;
                    break;
                case 2:
                    c5vy = C5VY.A05;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                default:
                    c5vy = C5VY.A0q;
                    break;
                case 8:
                    c5vy = C5VY.A0Y;
                    break;
                case 9:
                    c5vy = C5VY.A0U;
                    break;
                case 10:
                    c5vy = C5VY.A0V;
                    break;
                case 11:
                    c5vy = C5VY.A0W;
                    break;
                case 12:
                    c5vy = C5VY.A0S;
                    break;
                case 13:
                    c5vy = C5VY.A0X;
                    break;
                case 14:
                    c5vy = C5VY.A0T;
                    break;
            }
            String str2 = gifLoggingEvent.A04;
            C24750yX.A0G(str2, 0);
            String str3 = str2.equals("374882289330575") ? "Tenor GIF Keyboard" : str2.equals("406655189415060") ? "GIPHY" : "UNKNOWN_GIF_SOURCE";
            switch (gifLoggingEvent.A01.ordinal()) {
                case 0:
                    String strA0e = C18O.A0e();
                    CQL.A00 = strA0e;
                    boolean zA00 = AbstractC31971Xk.A00(c137236bs.A00);
                    C24750yX.A0G(strA0e, 0);
                    EnumC77263iL enumC77263iLA003 = AbstractC77253iK.A00(threadKeyBIw);
                    if (enumC77263iLA003 != enumC77263iL && enumC77263iLA003 != enumC77263iL2) {
                        c62112rgA0A = C18O.A0A(C273418w.A03(jly.A00), C18M.A00(497));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("creation_session_id", strA0e);
                            C62112rg.A07(c62112rgA0A, AbstractC93724aA.A00(89), 5);
                            c62112rgA0A.A0F(AbstractC93724aA.A00(415));
                            AbstractC93734aB.A1K(enumC77263iLA003, c62112rgA0A);
                            c62112rgA0A.A5N(AbstractC93724aA.A00(370), Boolean.valueOf(zA00));
                            c62112rgA0A.Beo();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (!C24750yX.areEqual(CQL.A00, "")) {
                        String str4 = CQL.A00;
                        C24750yX.A0G(str4, 0);
                        EnumC77263iL enumC77263iLA004 = AbstractC77253iK.A00(threadKeyBIw);
                        if (enumC77263iLA004 != enumC77263iL && enumC77263iLA004 != enumC77263iL2) {
                            C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(jly.A00), C18M.A00(496));
                            if (c62112rgA0A2.isSampled()) {
                                c62112rgA0A2.A7f("creation_session_id", str4);
                                AbstractC93734aB.A1K(enumC77263iLA004, c62112rgA0A2);
                                c62112rgA0A2.Beo();
                            }
                        }
                        CQL.A00 = "";
                        break;
                    }
                    break;
                case 3:
                    if (!C24750yX.areEqual(CQL.A00, "")) {
                        String str5 = CQL.A00;
                        String str6 = gifLoggingEvent.A05;
                        C24750yX.A0G(str5, 0);
                        EnumC77263iL enumC77263iLA005 = AbstractC77253iK.A00(threadKeyBIw);
                        if (enumC77263iLA005 != enumC77263iL && enumC77263iLA005 != enumC77263iL2) {
                            c62112rgA0A = C18O.A0A(C273418w.A03(jly.A00), C18M.A00(217));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("creation_session_id", str5);
                                c62112rgA0A.A5q(A00(c5vy), "send_source");
                                c62112rgA0A.A7f("item_id", "");
                                c62112rgA0A.A7f("item_collection_id", str2);
                                AbstractC93734aB.A1K(enumC77263iLA005, c62112rgA0A);
                                c62112rgA0A.A7f(AbstractC93724aA.A00(1506), str6);
                                c62112rgA0A.Beo();
                                break;
                            }
                        }
                    }
                    break;
                case 7:
                    if (!C24750yX.areEqual(CQL.A00, "")) {
                        str = CQL.A00;
                        C24750yX.A0G(str, 0);
                        enumC77263iLA002 = AbstractC77253iK.A00(threadKeyBIw);
                        if (enumC77263iLA002 != enumC77263iL && enumC77263iLA002 != enumC77263iL2) {
                            interfaceC12540aGA03 = C273418w.A03(jly.A00);
                            i = 498;
                            c62112rgA0A = C18O.A0A(interfaceC12540aGA03, C18M.A00(i));
                            if (!c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("creation_session_id", str);
                                c62112rgA0A.A5q(A00(c5vy), "send_source");
                                c62112rgA0A.A7f("item_id", "");
                                c62112rgA0A.A7f("item_collection_id", str3);
                                AbstractC93734aB.A1K(enumC77263iLA002, c62112rgA0A);
                                c62112rgA0A.Beo();
                                break;
                            }
                        }
                    }
                    break;
                case 8:
                    if (!C24750yX.areEqual(CQL.A00, "")) {
                        str = CQL.A00;
                        C24750yX.A0G(str, 0);
                        enumC77263iLA002 = AbstractC77253iK.A00(threadKeyBIw);
                        if (enumC77263iLA002 != enumC77263iL && enumC77263iLA002 != enumC77263iL2) {
                            interfaceC12540aGA03 = C273418w.A03(jly.A00);
                            i = 500;
                            c62112rgA0A = C18O.A0A(interfaceC12540aGA03, C18M.A00(i));
                            if (!c62112rgA0A.isSampled()) {
                            }
                        }
                    }
                    break;
                case 9:
                    if (!C24750yX.areEqual(CQL.A00, "")) {
                        String str7 = CQL.A00;
                        int i2 = gifLoggingEvent.A00;
                        C24750yX.A0G(str7, 0);
                        enumC77263iLA002 = AbstractC77253iK.A00(threadKeyBIw);
                        if (enumC77263iLA002 != enumC77263iL && enumC77263iLA002 != enumC77263iL2) {
                            c62112rgA0A = C18O.A0A(C273418w.A03(jly.A00), C18M.A00(499));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("creation_session_id", str7);
                                c62112rgA0A.A5q(A00(c5vy), "send_source");
                                c62112rgA0A.A6X("absolute_position", C18N.A0l(i2));
                                c62112rgA0A.A0E("is_download");
                                c62112rgA0A.A7f("item_collection_id", str2);
                                AbstractC93734aB.A1K(enumC77263iLA002, c62112rgA0A);
                                c62112rgA0A.Beo();
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A02) {
            return;
        }
        this.A02 = true;
    }
}
