package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.model.BatchOperationState;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.BitSet;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.Ewj */
/* loaded from: classes7.dex */
public final class C31979Ewj extends C1H4 {
    public static final InterfaceC89594Fw A09;
    public View A00;
    public FbUserSession A01;
    public G6C A02;
    public C35465Gsm A03;
    public MigColorScheme A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public ScheduledExecutorService A08;

    static {
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        A09 = new C51912Ru(5000.0d, 200.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A05(InterfaceC881248q interfaceC881248q, G6C g6c, String str) {
        int i;
        if ("edit_mode".equals(str)) {
            BatchOperationState batchOperationState = g6c.A08;
            if (batchOperationState != null) {
                i = 2132024487;
                if (batchOperationState.ordinal() != 1) {
                    i = 2132024414;
                }
            }
        } else {
            i = 2132033397;
            if (!g6c.A0G.A0G) {
                i = 2132023198;
            }
        }
        return AbstractC480029j.A08(interfaceC881248q, i);
    }

    public static final void A06(View view, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C185128nE c185128nE, G6C g6c, C35465Gsm c35465Gsm, C31979Ewj c31979Ewj, G8e g8e, MigColorScheme migColorScheme, ImmutableList immutableList, String str, ScheduledExecutorService scheduledExecutorService, int i) {
        if (i != 0) {
            boolean z = g6c.A0G.A0G;
            c35465Gsm.A05.A00.BST();
            SendButtonStates sendButtonStatesA00 = c35465Gsm.B0k().A0I;
            boolean zEquals = "edit_mode".equals(str);
            ListenableFuture listenableFutureA00 = c35465Gsm.A00(immutableList);
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                sendButtonStatesA00 = SendButtonStates.A00(ECF.A0m(c4ggA0e), sendButtonStatesA00, SendState.SENT);
            }
            if (zEquals) {
                BatchOperationState batchOperationState = BatchOperationState.IN_PROGRESS;
                InterfaceC36404HRe interfaceC36404HRe = c35465Gsm.A03.A00;
                G6B g6bB0n = interfaceC36404HRe.B0n();
                g6bB0n.A08 = batchOperationState;
                InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
                C1E6.A0E(new C35959H8x(4, migColorScheme, c31979Ewj, fbUserSession, c35465Gsm, view, interfaceC881248q), listenableFutureA00, scheduledExecutorService);
                return;
            }
            if (!z) {
                G6C g6cB0k = c35465Gsm.B0k();
                C209149wt c209149wt = new C209149wt();
                c209149wt.A00 = FOS.A05;
                c209149wt.A02 = FOQ.A03;
                C34416GQh c34416GQh = g6cB0k.A0G;
                String str2 = c34416GQh.A08;
                C34416GQh.A00(c209149wt, c185128nE, c34416GQh, str2);
                if (!g8e.A00(AbstractC480329m.A00(interfaceC881248q), fbUserSession, g6cB0k, c35465Gsm)) {
                    c35465Gsm.AGJ();
                }
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c34416GQh.A09 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                return;
            }
        } else if ("edit_mode".equals(str)) {
            return;
        }
        c35465Gsm.A01();
    }

    public static final void A07(View view, InterfaceC881248q interfaceC881248q, C35465Gsm c35465Gsm, MigColorScheme migColorScheme) {
        BatchOperationState batchOperationState = BatchOperationState.NONE;
        InterfaceC36404HRe interfaceC36404HRe = c35465Gsm.A03.A00;
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A08 = batchOperationState;
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
        if (view == null || view.getParent() == null) {
            return;
        }
        C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(null, view, AbstractC480029j.A08(interfaceC881248q, 2132024481), -1);
        c40986JaGA00.A02(migColorScheme.BHB());
        c40986JaGA00.A04(migColorScheme.B7S());
        c40986JaGA00.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x013c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        String str;
        C24750yX.A0G(c479229a, 0);
        C123285rG c123285rG = new C123285rG();
        InterfaceC89594Fw interfaceC89594Fw = A09;
        c123285rG.A02 = interfaceC89594Fw;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "bottom_composer");
        c51932RwA00.A03(C2IU.A01);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        c51932RwA00.A02 = interfaceC89594Fw;
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "bottom_composer");
        c51932RwA002.A03(C2IU.A00);
        c51932RwA002.A01(0.0f);
        c51932RwA002.A02(0.0f);
        c51932RwA002.A02 = interfaceC89594Fw;
        C2S1.A00(c479229a, new C123295rH(c123285rG, c51932RwA00, c51932RwA002));
        C272118f.A01(68201);
        if (C31351Sk.A01()) {
            G6C g6c = this.A02;
            if (g6c.A0J == EnumC32463FLf.A05 && (str = this.A07) != null) {
                this.A05.size();
                C29Y c29y = C29X.A02;
                C29X c29xA0S = AbstractC22362AkN.A0S(null, new C61672qw(C0RG.A00, 100.0f, 0), 0.0f, 1);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A00 = C1GB.A00(c41681s6);
                C41681s6 c41681s62 = c2h4A00.A00;
                C31857Eua c31857EuaA05 = C32052EyC.A05(c41681s62);
                FbUserSession fbUserSession = this.A01;
                C32052EyC c32052EyC = c31857EuaA05.A01;
                c32052EyC.A00 = fbUserSession;
                BitSet bitSet = c31857EuaA05.A02;
                bitSet.set(1);
                C35465Gsm c35465Gsm = this.A03;
                c32052EyC.A01 = c35465Gsm;
                bitSet.set(0);
                c32052EyC.A04 = g6c.A0U;
                bitSet.set(2);
                c32052EyC.A05 = true;
                MigColorScheme migColorScheme = this.A04;
                c32052EyC.A02 = migColorScheme;
                c32052EyC.A03 = str;
                AbstractC88894Cm.A03(bitSet, c31857EuaA05.A03);
                c31857EuaA05.A0D();
                c2h4A00.A00(c31857EuaA05.A01);
                C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s62);
                c22935Au7A05.A2L("");
                c22935Au7A05.A2Q(migColorScheme);
                c22935Au7A05.A2S(AbstractC480029j.A08(c2h4A00, 2132032848));
                c22935Au7A05.A01.A01 = new Gw6(7, fbUserSession, this, c35465Gsm);
                return AbstractC165607oQ.A0Y(c22935Au7A05.A2N(), c41681s6, c2h4A00, c29xA0S);
            }
        }
        FbUserSession fbUserSession2 = this.A01;
        C185128nE c185128nE = (C185128nE) AbstractC29061Hl.A06(fbUserSession2, 67152);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 99916);
        G8e g8e = (G8e) AbstractC272018e.A05(99936);
        ImmutableList immutableList = this.A05;
        int size = immutableList.size();
        C29Y c29y2 = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S2 = AbstractC22362AkN.A0S(null, new C61672qw(num, 100.0f, 0), 0.0f, 1);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A002 = C1GB.A00(c41681s63);
        String str2 = this.A06;
        if ("create_mode".equals(str2)) {
            ScheduledExecutorService scheduledExecutorService = this.A08;
            MigColorScheme migColorScheme2 = this.A04;
            G6C g6c2 = this.A02;
            C35465Gsm c35465Gsm2 = this.A03;
            View view = this.A00;
            C24750yX.A0G(g6c2, 0);
            if (!C0DB.A00(g6c2.A0I.A06(SendState.CHECKED))) {
                boolean z = AbstractC33379FoY.A00(g6c2);
                ViewOnClickListenerC34498GaW viewOnClickListenerC34498GaW = new ViewOnClickListenerC34498GaW(view, fbUserSession2, c2h4A002, c185128nE, g6c2, c35465Gsm2, this, g8e, migColorScheme2, immutableList, scheduledExecutorService);
                ViewOnClickListenerC34499GaX viewOnClickListenerC34499GaX = new ViewOnClickListenerC34499GaX(view, fbUserSession2, c273418wA02, c2h4A002, c185128nE, g6c2, c35465Gsm2, this, g8e, migColorScheme2, immutableList, str2, scheduledExecutorService, size);
                C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
                C41681s6 c41681s64 = c2h4A002.A00;
                C2H4 c2h4A003 = C1GB.A00(c41681s64);
                C41681s6 c41681s65 = c2h4A003.A00;
                C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s65);
                c22765ArHA05.A2L("");
                c22765ArHA05.A0M();
                c22765ArHA05.A0q(50.0f);
                c22765ArHA05.A0a(48.0f);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                AbstractC165617oR.A1J(c22765ArHA05, enumC45451zD, anonymousClass277);
                AnonymousClass277 anonymousClass2772 = AnonymousClass277.RIGHT;
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
                AbstractC165617oR.A1J(c22765ArHA05, enumC45451zD2, anonymousClass2772);
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
                AbstractC165617oR.A1F(c22765ArHA05, enumC45451zD3);
                c22765ArHA05.A2R(migColorScheme2);
                c22765ArHA05.A2T(AbstractC480029j.A08(c2h4A003, 2132032623));
                c22765ArHA05.A2M(z);
                c22765ArHA05.A2Q(viewOnClickListenerC34498GaW);
                c2h4A003.A00(c22765ArHA05.A2N());
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s65);
                c24067BZoA05.A2L("");
                c24067BZoA05.A0M();
                c24067BZoA05.A0q(50.0f);
                c24067BZoA05.A0a(48.0f);
                AbstractC165617oR.A1J(c24067BZoA05, enumC45451zD2, anonymousClass277);
                AbstractC165617oR.A1J(c24067BZoA05, enumC45451zD, anonymousClass2772);
                AbstractC165617oR.A1F(c24067BZoA05, enumC45451zD3);
                c24067BZoA05.A2R(migColorScheme2);
                c24067BZoA05.A2T(A05(c2h4A003, g6c2, str2));
                c24067BZoA05.A2A("start_room_button_test_key");
                c24067BZoA05.A2M(z);
                c24067BZoA05.A2Q(viewOnClickListenerC34499GaX);
                c2h4A003.A00(c24067BZoA05.A2N());
                c1gbA2N = C2H5.A0Y(c41681s64, c2h4A003, c29xA00);
            }
        } else {
            ScheduledExecutorService scheduledExecutorService2 = this.A08;
            MigColorScheme migColorScheme3 = this.A04;
            G6C g6c3 = this.A02;
            C35465Gsm c35465Gsm3 = this.A03;
            View view2 = this.A00;
            C22935Au7 c22935Au7A052 = C22936Au8.A05(c2h4A002.A00);
            c22935Au7A052.A2L("");
            c22935Au7A052.A2Q(migColorScheme3);
            c22935Au7A052.A2S(A05(c2h4A002, g6c3, str2));
            C24750yX.A0G(g6c3, 0);
            c22935Au7A052.A2M((C0DB.A00(g6c3.A0I.A06(SendState.CHECKED)) || AbstractC33379FoY.A00(g6c3)) && !("edit_mode".equals(str2) && g6c3.A08 == BatchOperationState.IN_PROGRESS));
            c22935Au7A052.A01.A01 = new GwH(view2, fbUserSession2, c2h4A002, c185128nE, g6c3, c35465Gsm3, this, g8e, migColorScheme3, immutableList, str2, scheduledExecutorService2, size);
            c1gbA2N = c22935Au7A052.A2N();
        }
        return AbstractC165607oQ.A0Z(c1gbA2N, c41681s63, c2h4A002, c29xA0S2);
    }
}
