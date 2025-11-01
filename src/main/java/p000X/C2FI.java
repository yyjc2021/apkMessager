package p000X;

import android.net.Uri;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Absent;
import com.google.common.base.Optional;

/* renamed from: X.2FI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2FI extends C4M2 implements C4J3 {
    public Optional A00;
    public boolean A01;
    public final InterfaceC17960lN A02;
    public final C4Lm A03;
    public final C2FG A04;

    public C2FI(C4Lm c4Lm, C2FG c2fg) {
        C24750yX.A0G(c4Lm, 1);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C24750yX.A0G(interfaceC17960lN, 3);
        this.A03 = c4Lm;
        this.A04 = c2fg;
        this.A02 = interfaceC17960lN;
        this.A00 = Absent.INSTANCE;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2FI) */
    public static final synchronized void A00(C2FI c2fi) {
        synchronized (c2fi) {
            if (!c2fi.A01) {
                c2fi.A00 = c2fi.A04.A00();
                c2fi.A01 = true;
            }
        }
    }

    @Override // p000X.C4J3
    public synchronized void CH5(CallerContext callerContext, C2CD c2cd, int i, boolean z, boolean z2) {
        C57852iT c57852iT;
        C24750yX.A0G(c2cd, 0);
        A00(this);
        if (!this.A00.isPresent() && this.A03.Cgb(c2cd)) {
            C2FG c2fg = this.A04;
            Uri uri = c2cd.A05;
            C24750yX.A0C(uri);
            long jNow = this.A02.now();
            String strA0G = callerContext.A0G();
            String str = callerContext.A02;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            String str2 = callerContext.A04;
            if (str2 == null) {
                str2 = XplatRemoteAsset.UNKNOWN;
            }
            synchronized (c2fg) {
                C48c c48cEdit = c2fg.A00.edit();
                c48cEdit.CkF(c2fg.A09, uri.toString());
                c48cEdit.Ck8(c2fg.A01, i);
                c48cEdit.CkB(c2fg.A05, jNow);
                C48c c48cPutBoolean = c48cEdit.putBoolean(c2fg.A08, z).putBoolean(c2fg.A07, z2);
                c48cPutBoolean.CkF(c2fg.A03, strA0G);
                c48cPutBoolean.CkF(c2fg.A02, str);
                c48cPutBoolean.CkF(c2fg.A04, str2);
                c48cPutBoolean.commit();
                Object obj = c2fg.A00().get();
                C24750yX.A0C(obj);
                c57852iT = (C57852iT) obj;
            }
            this.A00 = Optional.m407of(c57852iT);
        }
    }

    @Override // p000X.C4M2, p000X.InterfaceC90054Ia
    public synchronized void CPs(C2CD c2cd, String str, boolean z) {
        C57852iT c57852iT;
        C24750yX.A0G(c2cd, 0);
        if (!z) {
            A00(this);
            if (this.A00.isPresent() && !((C57852iT) this.A00.get()).A03.isPresent() && C24750yX.areEqual(((C57852iT) this.A00.get()).A02, c2cd.A05)) {
                C2FG c2fg = this.A04;
                Object obj = this.A00.get();
                C24750yX.A0C(obj);
                C57852iT c57852iT2 = (C57852iT) obj;
                long jNow = this.A02.now();
                synchronized (c2fg) {
                    C24750yX.A0G(c57852iT2, 0);
                    String string = c57852iT2.A02.toString();
                    FbSharedPreferences fbSharedPreferences = c2fg.A00;
                    if (!C24750yX.areEqual(string, fbSharedPreferences.BGH(c2fg.A09))) {
                        throw C18N.A0k();
                    }
                    C48c c48cEdit = fbSharedPreferences.edit();
                    c48cEdit.CkB(c2fg.A06, jNow);
                    c48cEdit.commit();
                    Object obj2 = c2fg.A00().get();
                    C24750yX.A0C(obj2);
                    c57852iT = (C57852iT) obj2;
                }
                this.A00 = Optional.fromNullable(c57852iT);
            }
        }
    }
}
