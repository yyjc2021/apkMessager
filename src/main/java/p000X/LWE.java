package p000X;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class LWE extends AbstractC36456HTr {

    /* renamed from: $t */
    public final int f2731$t;
    public final Object A00;

    public LWE(Object obj, int i) {
        this.f2731$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0100 A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #3 {all -> 0x0125, blocks: (B:115:0x0084, B:117:0x0088, B:150:0x00f7, B:147:0x00eb, B:162:0x011d, B:163:0x0120, B:151:0x00fa, B:153:0x0100, B:155:0x010b, B:159:0x0112, B:154:0x0108, B:157:0x0110, B:118:0x0094, B:120:0x0098, B:122:0x009e, B:136:0x00d3, B:137:0x00d8, B:123:0x00a3, B:125:0x00a9, B:127:0x00ad, B:128:0x00b2, B:134:0x00cb, B:131:0x00b8, B:133:0x00c8, B:141:0x00e0, B:142:0x00e3, B:144:0x00e5, B:145:0x00e9), top: B:173:0x0084, inners: #0, #4 }] */
    @Override // p000X.AbstractC36456HTr, p000X.C49N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqs(Activity activity) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        switch (this.f2731$t) {
            case 0:
                LifecycleOwner lifecycleOwnerA0X = ((Fragment) this.A00).getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0584);
                if (lifecycleOwnerA0X instanceof OV9) {
                    return ((OV9) lifecycleOwnerA0X).Bqr();
                }
                return false;
            case 1:
                AbstractC44967LEr abstractC44967LEr = (AbstractC44967LEr) this.A00;
                if (abstractC44967LEr instanceof LtJ) {
                    LtJ.A04((LtJ) abstractC44967LEr, EnumC46611MHt.A2K);
                }
                boolean z = abstractC44967LEr.mFragmentManager.A0T() <= 1;
                InterfaceC50408ORj interfaceC50408ORj = abstractC44967LEr.A04;
                if (!z) {
                    if (interfaceC50408ORj != null) {
                        AccountLoginActivity accountLoginActivity = (AccountLoginActivity) interfaceC50408ORj;
                        accountLoginActivity.A06 = accountLoginActivity.A05;
                    }
                    return false;
                }
                if (interfaceC50408ORj == null) {
                    return true;
                }
                AccountLoginActivity accountLoginActivity2 = (AccountLoginActivity) interfaceC50408ORj;
                NM3 nm3 = accountLoginActivity2.A04;
                AnonymousClass066.A00(nm3);
                nm3.A01();
                C46762MOq c46762MOq = accountLoginActivity2.A07;
                if (c46762MOq == null) {
                    return true;
                }
                MS5 ms5 = c46762MOq.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = ms5.A01;
                c1ye.A05("messaging.accountlogin.interactions.AccountLoginExitSpec", "onExit");
                try {
                    if (ms5.A02 != null) {
                        if (ms5.A02 != C1Y5.A03) {
                        }
                        return true;
                    }
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = ms5.A01;
                    c1ye2.A02("messaging.accountlogin.interactions.mobile.impl.FinishOnExitImpl");
                    try {
                        try {
                            C4H2 c4h2 = ms5.A00;
                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.accountlogin.plugins.interactions.mobile.AccountloginInteractionsMobileKillSwitch")) == null) {
                                int i2 = C1Y5.A00;
                                int i3 = AbstractC46720MNa.A00;
                                if (i3 != i2 || (bool = AbstractC46720MNa.A01) == null) {
                                    if (AbstractC46720MNa.A01 == null || i3 != i2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2.A03("messaging.accountlogin.interactions.mobile.AccountloginInteractionsMobileKillSwitch");
                                        try {
                                            try {
                                                AbstractC46720MNa.A01 = true;
                                                AbstractC46720MNa.A00 = i2;
                                            } finally {
                                                c1ye2.A01();
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    zBooleanValue = AbstractC46720MNa.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolBZU.booleanValue();
                            }
                            if (zBooleanValue) {
                                ms5.A02 = C1Y5.A02;
                            } else {
                                ms5.A02 = C1Y5.A03;
                            }
                            C18P.A17(c1ye2);
                            if (ms5.A02 != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.accountlogin.interactions.mobile.impl.FinishOnExitImpl", "onExit");
                                try {
                                    try {
                                        accountLoginActivity2.finish();
                                        C18P.A18(c1ye);
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            }
                            return true;
                        } catch (Exception e3) {
                            ms5.A02 = C1Y5.A03;
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                    }
                    C0CT.A00(j, i);
                    throw th;
                } finally {
                    c1ye.A00();
                }
            case 2:
                C19p c19pA0C = C18O.A0C();
                C46207LtH c46207LtH = (C46207LtH) this.A00;
                c19pA0C.A05(c46207LtH);
                ((C48669NFw) c46207LtH.A05.get()).A01(C0RG.A15);
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0021  */
    @Override // p000X.AbstractC36456HTr, p000X.C49N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean CAm(Activity activity, KeyEvent keyEvent, int i) {
        View view;
        switch (this.f2731$t) {
            case 0:
                ((Fragment) this.A00).getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0584);
                return null;
            case 1:
            case 2:
            case 3:
            default:
                return null;
            case 4:
                int unicodeChar = keyEvent.getUnicodeChar();
                Boolean boolA0K = AnonymousClass001.A0K();
                if (i == 67) {
                    LTU ltu = (LTU) this.A00;
                    if (ltu.A00 > 0) {
                        view = ltu.A04;
                    } else {
                        if (!Character.isDigit(unicodeChar)) {
                            return null;
                        }
                        view = ((LTU) this.A00).A0b[Character.digit(unicodeChar, 10)];
                    }
                }
                view.performClick();
                return boolA0K;
        }
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public Boolean CAs(Activity activity, KeyEvent keyEvent, int i) {
        if (this.f2731$t != 0) {
            return null;
        }
        ((Fragment) this.A00).getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0584);
        return null;
    }
}
