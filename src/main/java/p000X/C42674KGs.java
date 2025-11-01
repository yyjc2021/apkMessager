package p000X;

import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.KGs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42674KGs implements InterfaceC44608KzS {
    public final /* synthetic */ SIQ A00;

    public C42674KGs(SIQ siq) {
        this.A00 = siq;
    }

    public static final CO5 A00(C5VY c5vy) {
        switch (c5vy.ordinal()) {
            case 2:
                return CO5.A0I;
            case 3:
            case 5:
            default:
                return CO5.A0Q;
            case 4:
                return CO5.A0K;
            case 6:
                return CO5.A0F;
            case 7:
                return CO5.A0G;
            case 8:
                return CO5.A04;
            case 9:
                return CO5.A0J;
            case 10:
                return CO5.A0L;
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void BfO() {
        SIQ siq = this.A00;
        if (siq.A0W != null) {
            FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(siq);
            JVH jvh = (JVH) ECG.A0t(siq.A0C);
            ThreadKey threadKey = siq.A0J;
            String str = siq.A0W;
            C24750yX.A0H(fbUserSessionA0I, 0, str);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(jvh.A00), "msg_click_ai_sticker_try_again");
            if (c62112rgA0A.isSampled()) {
                AbstractC36435HSq.A1T(c62112rgA0A, str);
                c62112rgA0A.A5q(CO5.A0N, "send_source");
                c62112rgA0A.A6X("thread_id", Long.valueOf((threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w()));
                AbstractC93734aB.A1K(AbstractC202359ip.A00(threadKey, false), c62112rgA0A);
                c62112rgA0A.Beo();
            }
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void BjD() {
        SIQ siq = this.A00;
        if (siq.A0g()) {
            return;
        }
        AbstractC1072652a.A01(((AbstractC39182Ii6) siq).A04);
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWW(Sticker sticker, int i) {
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWd(Sticker sticker, C5VY c5vy, String str, int i, boolean z) {
        String strA00;
        SIQ siq = this.A00;
        if (siq.A0W != null) {
            FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(siq);
            JVH jvh = (JVH) ECG.A0t(siq.A0C);
            String str2 = siq.A0W;
            String strA05 = SIQ.A05(siq);
            long j = i;
            ThreadKey threadKey = siq.A0J;
            EnumC143496nE enumC143496nE = sticker.A0A;
            if (enumC143496nE != EnumC143496nE.AVATAR || (strA00 = sticker.A00()) == null) {
                strA00 = sticker.A0D;
            }
            String str3 = sticker.A0F;
            boolean zContainsKey = siq.A0Z.containsKey(str3);
            Boolean boolValueOf = Boolean.valueOf(z);
            C24750yX.A0I(fbUserSessionA0I, str2);
            AbstractC22360AkL.A1P(strA00, str3);
            if (enumC143496nE == EnumC143496nE.PAIR_AI_GENERATED) {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(jvh.A00), "msg_impression_sticker");
                if (c62112rgA0A.isSampled()) {
                    AbstractC36435HSq.A1T(c62112rgA0A, str2);
                    c62112rgA0A.A5q(A00(c5vy), "send_source");
                    c62112rgA0A.A6X("absolute_position", Long.valueOf(j));
                    c62112rgA0A.A5N("is_download", Boolean.valueOf(zContainsKey));
                    c62112rgA0A.A7f("search_query", str);
                    c62112rgA0A.A7f("mnet_request_id", strA05);
                    c62112rgA0A.A7f("item_id", strA00);
                    c62112rgA0A.A7f("item_collection_id", str3);
                    c62112rgA0A.A5q(AbstractC202349io.A00(enumC143496nE, str3), "sticker_type");
                    AbstractC36441HSw.A0W(c62112rgA0A, boolValueOf, (threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w());
                }
            }
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWf(Sticker sticker, String str, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    @Override // p000X.InterfaceC44608KzS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CWn(Sticker sticker, C5VY c5vy, Boolean bool, String str, String str2, int i) {
        String strA00;
        String str3;
        SIQ siq = this.A00;
        siq.A0h();
        InterfaceC44465Kx7 interfaceC44465Kx7 = siq.A0O;
        if (interfaceC44465Kx7 != null) {
            interfaceC44465Kx7.CWm(sticker, c5vy);
        }
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(siq);
        siq.A0E.get();
        if (!C174048Ar.A01(sticker)) {
            ((N0N) ECG.A0t(siq.A0B)).A00(fbUserSessionA0I, sticker, new C42678KGw(fbUserSessionA0I, this, siq.A0Z.containsKey("recent_tab_id") ? 1 : 0));
            if (C5x9.A01(sticker)) {
                siq.A08.get();
                C71T.A01(fbUserSessionA0I, sticker.A0D);
            }
        }
        if (siq.A0W == null || c5vy == C5VY.A0R) {
            return;
        }
        JVH jvh = (JVH) ECG.A0t(siq.A0C);
        String str4 = siq.A0W;
        String strA05 = SIQ.A05(siq);
        long j = i;
        ThreadKey threadKey = siq.A0J;
        EnumC143496nE enumC143496nE = sticker.A0A;
        if (enumC143496nE != EnumC143496nE.AVATAR || (strA00 = sticker.A00()) == null) {
            strA00 = sticker.A0D;
        }
        String str5 = sticker.A0F;
        boolean zContainsKey = siq.A0Z.containsKey(str5);
        C24750yX.A0I(fbUserSessionA0I, str4);
        C18O.A1O(c5vy, 3, strA00);
        C24750yX.A0G(str5, 8);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(jvh.A00), AbstractC165597oP.A00(24));
        if (c62112rgA0A.isSampled()) {
            AbstractC36435HSq.A1T(c62112rgA0A, str4);
            c62112rgA0A.A5q(A00(c5vy), "send_source");
            c62112rgA0A.A7f("item_id", strA00);
            c62112rgA0A.A5q(AbstractC202349io.A00(enumC143496nE, str5), "sticker_type");
            c62112rgA0A.A7f("mnet_request_id", strA05);
            c62112rgA0A.A6X("absolute_position", Long.valueOf(j));
            c62112rgA0A.A7f("item_collection_id", str5);
            c62112rgA0A.A5N("is_download", Boolean.valueOf(zContainsKey));
            c62112rgA0A.A7f("search_query", str);
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -1446666299:
                        str3 = "keyframes";
                        if (!str2.equals(str3)) {
                            str3 = null;
                            break;
                        }
                        break;
                    case -1096937569:
                        str3 = "lottie";
                        if (!str2.equals(str3)) {
                        }
                        break;
                    case 111145:
                        str3 = "png";
                        if (!str2.equals(str3)) {
                        }
                        break;
                    case 3645340:
                        str3 = "webp";
                        if (!str2.equals(str3)) {
                        }
                        break;
                }
            }
            c62112rgA0A.A7f("format", str3);
            AbstractC36441HSw.A0W(c62112rgA0A, bool, (threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w());
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void Clr() {
        SIQ siq = this.A00;
        View viewFindViewWithTag = siq.A0T.findViewWithTag("generated_tab_id");
        if (viewFindViewWithTag != null) {
            C1E6.A0D(new KJI(viewFindViewWithTag, this, 17), ((C71T) siq.A08.get()).A02(AbstractC36439HSu.A0I(siq)));
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void CmH(EditText editText, InterfaceC44271Kts interfaceC44271Kts) {
        this.A00.A0a(editText, interfaceC44271Kts, new C42534KBg(this, 3));
    }

    @Override // p000X.InterfaceC44608KzS
    public void DJN(int i) {
        SIQ siq = this.A00;
        SIQ.A0B(AbstractC22358AkJ.A0N(siq.getContext()), siq, i);
    }
}
