package p000X;

import android.os.Bundle;

/* renamed from: X.17U */
/* loaded from: classes.dex */
public final class C17U extends C0Q8 {

    /* renamed from: $t */
    public final int f34$t;

    public C17U(int i) {
        this.f34$t = i;
    }

    @Override // p000X.C0Q8
    public Class A00() {
        Class cls;
        switch (this.f34$t) {
            case 0:
                cls = String.class;
                break;
            case 1:
                cls = Integer.class;
                break;
            case 2:
                cls = Boolean.class;
                break;
            case 3:
                cls = Long.class;
                break;
            default:
                cls = null;
                break;
        }
        return cls;
    }

    @Override // p000X.C0Q8
    public /* bridge */ /* synthetic */ void A02(Bundle bundle, Object obj, String str) {
        switch (this.f34$t) {
            case 0:
                bundle.putString(str, (String) obj);
                break;
            case 1:
                bundle.putInt(str, AnonymousClass001.A01(obj));
                break;
            case 2:
                bundle.putBoolean(str, AnonymousClass001.A1U(obj));
                break;
            case 3:
                bundle.putLong(str, AnonymousClass001.A07(obj));
                break;
        }
    }

    @Override // p000X.C0Q8
    public /* bridge */ /* synthetic */ void A03(C11S c11s, Object obj, String str) {
        switch (this.f34$t) {
            case 0:
                c11s.CkG(str, (String) obj);
                break;
            case 1:
                c11s.Ck9(str, AnonymousClass001.A01(obj));
                break;
            case 2:
                c11s.Cjz(str, AnonymousClass001.A1U(obj));
                break;
            case 3:
                c11s.CkC(str, AnonymousClass001.A07(obj));
                break;
        }
    }

    @Override // p000X.C0Q8
    public /* bridge */ /* synthetic */ void A04(InterfaceC252510i interfaceC252510i, C11T c11t, Object obj, String str) {
        Object objValueOf;
        switch (this.f34$t) {
            case 0:
                String str2 = (String) obj;
                AnonymousClass066.A00(str2);
                C24750yX.A0I(str, str2);
                objValueOf = ((C07920Cv) c11t).getString(str, str2);
                break;
            case 1:
                Number number = (Number) obj;
                int iIntValue = number == null ? 0 : number.intValue();
                C24750yX.A0G(str, 0);
                objValueOf = Integer.valueOf(((C07920Cv) c11t).getInt(str, iIntValue));
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool == null ? false : bool.booleanValue();
                C24750yX.A0G(str, 0);
                objValueOf = Boolean.valueOf(((C07920Cv) c11t).getBoolean(str, zBooleanValue));
                break;
            case 3:
                Number number2 = (Number) obj;
                long jLongValue = number2 == null ? Long.MAX_VALUE : number2.longValue();
                C24750yX.A0G(str, 0);
                objValueOf = Long.valueOf(((C07920Cv) c11t).getLong(str, jLongValue));
                break;
            default:
                return;
        }
        interfaceC252510i.onResult(objValueOf);
    }
}
