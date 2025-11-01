package p000X;

import com.google.common.base.Objects;

/* renamed from: X.9yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC209939yo {
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(InterfaceC21876Abv interfaceC21876Abv, InterfaceC21876Abv interfaceC21876Abv2) {
        boolean zEqual;
        if ((interfaceC21876Abv instanceof AD2) && (interfaceC21876Abv2 instanceof AD2)) {
            AD2 ad2 = (AD2) interfaceC21876Abv;
            AD2 ad22 = (AD2) interfaceC21876Abv2;
            if (Objects.equal(ad2.A04, ad22.A04) && ad2.A0I == ad22.A0I && Objects.equal(ad2.A02, ad22.A02) && C24750yX.areEqual(ad2.A06, ad22.A06)) {
                zEqual = C24750yX.areEqual(ad2.A07, ad22.A07);
                if (!zEqual) {
                }
            }
        } else if ((interfaceC21876Abv instanceof C35270GpD) && (interfaceC21876Abv2 instanceof C35270GpD)) {
            if (((C35270GpD) interfaceC21876Abv).A00 == ((C35270GpD) interfaceC21876Abv2).A00) {
                return true;
            }
        } else if ((interfaceC21876Abv instanceof AD1) && (interfaceC21876Abv2 instanceof AD1)) {
            AD1 ad1 = (AD1) interfaceC21876Abv;
            AD1 ad12 = (AD1) interfaceC21876Abv2;
            if (ad1.A00 == ad12.A00 && C24750yX.areEqual(ad1.A02, ad12.A02)) {
                zEqual = Objects.equal(ad1.A01, ad12.A01);
                if (!zEqual) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A01(InterfaceC21876Abv interfaceC21876Abv, InterfaceC21876Abv interfaceC21876Abv2) {
        int i;
        int i2;
        if ((interfaceC21876Abv instanceof AD2) && (interfaceC21876Abv2 instanceof AD2)) {
            return C24750yX.areEqual(((AD2) interfaceC21876Abv).A07, ((AD2) interfaceC21876Abv2).A07);
        }
        if (!(interfaceC21876Abv instanceof C35270GpD) || !(interfaceC21876Abv2 instanceof C35270GpD)) {
            if ((interfaceC21876Abv instanceof AD1) && (interfaceC21876Abv2 instanceof AD1)) {
                i = ((AD1) interfaceC21876Abv).A00;
                i2 = ((AD1) interfaceC21876Abv2).A00;
            }
        }
        i = ((C35270GpD) interfaceC21876Abv).A00;
        i2 = ((C35270GpD) interfaceC21876Abv2).A00;
        return i == i2;
    }
}
