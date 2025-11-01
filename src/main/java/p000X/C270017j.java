package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.17j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C270017j implements C48Y {

    /* renamed from: $t */
    public final int f49$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    private final void A00(C0SP c0sp) throws JSONException {
        byte[] bArr;
        C15840g2 c15840g2A00;
        Object next;
        Boolean boolValueOf = null;
        if (c0sp != null) {
            bArr = c0sp.A01;
            boolValueOf = Boolean.valueOf(c0sp.A00);
        } else {
            bArr = null;
        }
        C068708h c068708h = (C068708h) this.A02;
        String str = this.A03;
        InterfaceC14230dF interfaceC14230dF = (InterfaceC14230dF) this.A00;
        if (bArr != null && (c15840g2A00 = C068008a.A00(bArr)) != null) {
            List list = c15840g2A00.A00;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (C24750yX.areEqual(((C16570ie) next).A00, str)) {
                        break;
                    }
                }
            }
            C16570ie c16570ie = (C16570ie) next;
            if (c16570ie != null) {
                List list2 = c16570ie.A01;
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (C24750yX.areEqual(((C16260gk) next2).A00, interfaceC14230dF.getId())) {
                        if (next2 != null) {
                            ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
                            ArrayList arrayListA0v2 = AnonymousClass001.A0v(list);
                            arrayListA0v.remove(next2);
                            C16570ie c16570ie2 = new C16570ie();
                            c16570ie2.A00 = str;
                            c16570ie2.A01 = arrayListA0v;
                            arrayListA0v2.remove(c16570ie);
                            arrayListA0v2.add(c16570ie2);
                            C15840g2 c15840g2 = new C15840g2();
                            c15840g2.A00 = arrayListA0v2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            byte[] bArrA01 = C068008a.A01(c15840g2);
                            if (bArrA01 != null) {
                                if (C24750yX.areEqual(boolValueOf, true)) {
                                    str = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
                                }
                                c068708h.A03(str, bArrA01, false).A04(new C270117k((C22I) this.A01, 1));
                                return;
                            }
                        }
                    }
                }
            }
        }
        ((C22I) this.A01).A05(C11260To.A00);
    }

    public C270017j(C22I c22i, InterfaceC14230dF interfaceC14230dF, C068708h c068708h, String str, int i) {
        this.f49$t = i;
        if (i != 0) {
            this.A01 = c22i;
            this.A02 = c068708h;
            this.A03 = str;
            this.A00 = interfaceC14230dF;
        } else {
            this.A02 = c068708h;
            this.A03 = str;
            this.A00 = interfaceC14230dF;
            this.A01 = c22i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(C0SP c0sp) throws JSONException {
        C22I c22i;
        C11700Vi c11700Vi;
        byte[] bArr;
        List list;
        Object next;
        List list2;
        Object next2;
        byte[] bArr2;
        if (c0sp == null || (bArr = c0sp.A01) == null || bArr.length == 0) {
            C22I c22i2 = (C22I) this.A01;
            c11700Vi = C11700Vi.A00;
            c22i = c22i2;
        } else {
            String str = this.A03;
            InterfaceC14230dF interfaceC14230dF = (InterfaceC14230dF) this.A00;
            C15840g2 c15840g2A00 = C068008a.A00(bArr);
            if (c15840g2A00 != null && (list = c15840g2A00.A00) != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (C24750yX.areEqual(((C16570ie) next).A00, str)) {
                            break;
                        }
                    }
                }
                C16570ie c16570ie = (C16570ie) next;
                if (c16570ie != null && (list2 = c16570ie.A01) != null) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it2.next();
                            if (C24750yX.areEqual(((C16260gk) next2).A00, interfaceC14230dF.getId())) {
                                break;
                            }
                        }
                    }
                    C16260gk c16260gk = (C16260gk) next2;
                    if (c16260gk != null && (bArr2 = c16260gk.A01) != null) {
                        C22I c22i3 = (C22I) this.A01;
                        C0V9 c0v9 = new C0V9();
                        c0v9.A00 = bArr2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c11700Vi = c0v9;
                        c22i = c22i3;
                    }
                }
            }
        }
        c22i.A05(c11700Vi);
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) throws JSONException {
        C0SP c0sp = (C0SP) obj;
        if (this.f49$t != 0) {
            A01(c0sp);
        } else {
            A00(c0sp);
        }
    }
}
