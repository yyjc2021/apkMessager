package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.spm.SentencePieceModel;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.MyK */
/* loaded from: classes9.dex */
public final class C48267MyK {
    public FbUserSession A00;

    public static final C46107LqW A00(InterfaceC50838Of8 interfaceC50838Of8, MR1 mr1) {
        try {
            return AbstractC44811L6q.A0I(new SentencePieceModel(mr1.A00.A02(interfaceC50838Of8)), null);
        } catch (Throwable th) {
            return AbstractC44810L6p.A0P(null, th.getMessage(), false);
        }
    }

    public C46107LqW A01(InterfaceC50838Of8 interfaceC50838Of8, InterfaceC50838Of8 interfaceC50838Of82, C5GU c5gu, C48231Mwm c48231Mwm) {
        C46107LqW c46107LqWA0f;
        C46107LqW c46107LqWA0f2;
        C24750yX.A0G(interfaceC50838Of82, 2);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C273418w c273418wA00 = C273318u.A00(132715);
        C5GU c5gu2 = new C5GU((LightweightQuickPerformanceLogger) C273418w.A0D(C273518x.A00(131128)), 1011494143);
        N25 n25 = (N25) C1C7.A02(null, fbUserSession, 132713);
        C47256Mf5 c47256Mf5 = (C47256Mf5) C273418w.A0D(c273418wA00);
        C24750yX.A0G(n25, 1);
        C24750yX.A0G(c47256Mf5, 2);
        C46836MSb c46836MSb = new C46836MSb();
        c46836MSb.A00 = n25;
        c46836MSb.A02 = c47256Mf5;
        c46836MSb.A01 = c5gu2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA1H = AbstractC16250gj.A1H(interfaceC50838Of8, interfaceC50838Of82);
        C5GU c5gu3 = c46836MSb.A01;
        c5gu3.A00();
        try {
            C5GU c5gu4 = c46836MSb.A01;
            c5gu4.A01("voltron_module_loaded");
            C46107LqW c46107LqWA01 = c46836MSb.A00.A01(listA1H);
            if (c46107LqWA01.A02) {
                c5gu4.A01("models_downloaded");
                c46107LqWA0f = new C46107LqW(true, null, null);
            } else {
                c46107LqWA0f = AbstractC44811L6q.A0H(c46107LqWA01, null, false);
            }
        } catch (Throwable th) {
            c46107LqWA0f = AbstractC44812L6r.A0f(null, th);
        }
        boolean z = c46107LqWA0f.A02;
        if (z) {
            c5gu3.A04(true, null);
        } else {
            String str = c46107LqWA0f.A01;
            if (str == null) {
                str = "pytorch manager failure";
            }
            c5gu3.A04(false, str);
        }
        c5gu.A01("pytorch_download_models_end");
        if (!z) {
            return AbstractC44811L6q.A0H(c46107LqWA0f, null, false);
        }
        C47938Mqp c47938Mqp = new C47938Mqp();
        c47938Mqp.A01 = "spm";
        c47938Mqp.A00 = C273518x.A00(16880);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MWW mww = new MWW();
        mww.A00 = c47938Mqp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!mww.A00(null).A02) {
            return AbstractC44810L6p.A0P(null, "Failed to load SPM Voltron module", false);
        }
        c5gu.A01("voltron_load_end");
        C273418w c273418wA002 = C273318u.A00(132715);
        N25 n252 = (N25) C1C7.A02(null, fbUserSession, 132713);
        C47256Mf5 c47256Mf52 = (C47256Mf5) C273418w.A0D(c273418wA002);
        C24750yX.A0G(c47256Mf52, 1);
        C24750yX.A0G(n252, 2);
        MR1 mr1 = new MR1();
        mr1.A01 = c47256Mf52;
        mr1.A00 = n252;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C46107LqW c46107LqWA00 = A00(interfaceC50838Of82, mr1);
        c5gu.A01("spm_load_end");
        if (!c46107LqWA00.A02) {
            return AbstractC44811L6q.A0H(c46107LqWA00, null, false);
        }
        String strA02 = mr1.A00.A02(interfaceC50838Of8);
        if (strA02.length() == 0) {
            c46107LqWA0f2 = AbstractC44810L6p.A0P(null, "Model file not found", false);
        } else {
            N67.A00(interfaceC50838Of8);
            try {
                c46107LqWA0f2 = AbstractC44810L6p.A0P(AbstractC47462MiW.A00(strA02), null, true);
            } catch (Throwable th2) {
                c46107LqWA0f2 = AbstractC44812L6r.A0f(null, th2);
            }
        }
        c5gu.A01("pytorch_model_load_end");
        if (!c46107LqWA0f2.A02) {
            return AbstractC44811L6q.A0H(c46107LqWA0f2, null, false);
        }
        Object obj = c46107LqWA0f2.A00;
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C46777MPj c46777MPj = (C46777MPj) obj;
        Object obj2 = c46107LqWA00.A00;
        if (obj2 != null) {
            return AbstractC44810L6p.A0P(new NN2(interfaceC50838Of8, interfaceC50838Of82, c48231Mwm, (SentencePieceModel) obj2, c46777MPj), "", true);
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
