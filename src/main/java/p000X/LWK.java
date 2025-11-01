package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LWK extends LWM {

    /* renamed from: $t */
    public final int f2733$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public LWK(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2733$t = i;
        this.A01 = obj;
        this.A02 = obj3;
        this.A00 = obj4;
        this.A03 = obj2;
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void AUc(Activity activity) {
        if (this.f2733$t == 0) {
            C24750yX.A0G(activity, 0);
            ((FbFragmentActivity) activity).Co8(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[PHI: r1
      0x0096: PHI (r1v14 java.lang.Object) = (r1v12 java.lang.Object), (r1v15 java.lang.Object) binds: [B:31:0x0094, B:29:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ea -> B:83:0x00fc). Please report as a decompilation issue!!! */
    @Override // p000X.C46G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bo2(Activity activity, Intent intent, int i, int i2) {
        Object obj;
        C44871L9k c44871L9kA01;
        Object obj2;
        String stringExtra;
        InterfaceC44543KyP interfaceC44543KyP;
        C36443HSz c36443HSzA0Y;
        switch (this.f2733$t) {
            case 0:
                if (i == 1) {
                    if (i2 == -1) {
                        if (!MNO.A00) {
                            MNO.A00 = true;
                            Context context = (Context) this.A01;
                            C36624HaZ c36624HaZ = (C36624HaZ) this.A02;
                            C44871L9k c44871L9k = (C44871L9k) this.A00;
                            if (intent != null && intent.getData() != null) {
                                try {
                                    C0MD c0md = new C0MD();
                                    Uri data = intent.getData();
                                    AbstractC93754aD.A1N(context, data, 1);
                                    C0MD.A05(context, data, c0md, null, null);
                                    Uri uriFromFile = Uri.fromFile(c0md.A0A());
                                    if (uriFromFile != null) {
                                        AbstractC48607NBz.A01(uriFromFile, c36624HaZ, c44871L9k);
                                    }
                                } catch (RuntimeException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } else if (i2 == 0) {
                        C36624HaZ c36624HaZ2 = (C36624HaZ) this.A02;
                        Object objA0e = AbstractC44810L6p.A0e((C44871L9k) this.A00, 1);
                        if (objA0e instanceof LDQ) {
                            InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) objA0e).A00;
                            AbstractC48586NBb.A00 = c36624HaZ2;
                            C44871L9k c44871L9kA0v = AbstractC44812L6r.A0v();
                            if (c36624HaZ2 != null) {
                                AbstractC36680HbT.A00(c36624HaZ2, c44871L9kA0v, interfaceC44543KyP2);
                            }
                        }
                    }
                }
                obj = this.A03;
                break;
            case 1:
                C24750yX.A0G(activity, 0);
                if (activity instanceof FbFragmentActivity) {
                    ((FbFragmentActivity) activity).Co8(this);
                }
                if (i == 42625) {
                    if (i2 == -1) {
                        stringExtra = intent != null ? intent.getStringExtra("extra_result_code") : null;
                        interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                        if (interfaceC44543KyP == null || stringExtra == null) {
                            return;
                        }
                        c36443HSzA0Y = AbstractC44810L6p.A0Y();
                        c36443HSzA0Y.A04(stringExtra, 0);
                    } else if (intent == null || (stringExtra = intent.getStringExtra("extra_result_error_code")) == null) {
                        Object stringExtra2 = -1;
                        stringExtra = intent != null ? intent.getStringExtra("extra_result_error_message") : null;
                        interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                        if (stringExtra == null) {
                            return;
                        }
                        c36443HSzA0Y = AbstractC44810L6p.A0Y();
                        c36443HSzA0Y.A04(stringExtra2, 0);
                        c36443HSzA0Y.A03(stringExtra);
                    }
                    AbstractC44810L6p.A1H(c36443HSzA0Y.A01(), interfaceC44543KyP, this.A00);
                    return;
                }
                return;
            case 2:
                C36443HSz c36443HSzA0Y2 = AbstractC44810L6p.A0Y();
                c36443HSzA0Y2.A02(this.A00);
                if (i2 == -1) {
                    c36443HSzA0Y2.A03("");
                    c44871L9kA01 = c36443HSzA0Y2.A01();
                    obj2 = this.A03;
                } else {
                    c44871L9kA01 = c36443HSzA0Y2.A01();
                    obj2 = this.A02;
                }
                AbstractC44810L6p.A1H(c44871L9kA01, (InterfaceC44543KyP) obj2, this.A01);
                return;
            case 3:
                if (i == 7823) {
                    Uri data2 = (intent == null || intent.getData() == null) ? (Uri) this.A03 : intent.getData();
                    try {
                        C0MD c0md2 = new C0MD();
                        C24750yX.A0I(activity, data2);
                        C0MD.A05(activity, data2, c0md2, null, null);
                        Uri uriFromFile2 = Uri.fromFile(c0md2.A0A());
                        if (i2 == -1) {
                            ((InterfaceC50537OXl) this.A01).CEV(uriFromFile2);
                        } else {
                            ((InterfaceC50537OXl) this.A01).BtF(uriFromFile2);
                        }
                    } catch (SecurityException e2) {
                        C18960nH.A0Q("PaymentsMediaHelper", e2, ECE.A00(397));
                        ((InterfaceC50537OXl) this.A01).BtF(data2);
                    }
                }
                obj = this.A02;
                break;
            default:
                if (i == 111) {
                    C51q c51q = (C51q) this.A00;
                    ((FbFragmentActivity) c51q.A00).Co8(this);
                    String[] strArr = (String[]) this.A01;
                    String[] strArr2 = (String[]) this.A03;
                    String[] strArr3 = (String[]) this.A02;
                    String[] strArrA04 = C51q.A04(c51q, strArr);
                    String[] strArrA042 = C51q.A04(c51q, strArr2);
                    String[] strArrA043 = C51q.A04(c51q, strArr3);
                    int length = strArrA04.length;
                    int length2 = strArrA042.length;
                    int i3 = length + length2;
                    if (strArrA043.length + i3 == 0) {
                        c51q.A02.onPermissionsGranted();
                    } else {
                        String[] strArr4 = new String[i3];
                        System.arraycopy(strArrA04, 0, strArr4, 0, length);
                        System.arraycopy(strArrA042, 0, strArr4, length, length2);
                        c51q.A02.onPermissionsNotGranted(strArr4, strArrA043);
                    }
                    C51q.A01(c51q, strArrA042);
                    C51q.A01(c51q, strArr3);
                    return;
                }
                return;
        }
        ((FbFragmentActivity) obj).Co8(this);
    }
}
