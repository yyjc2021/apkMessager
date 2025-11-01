package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.Iterator;

/* renamed from: X.Amx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22519Amx extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public boolean A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:10:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    @Override // p000X.AbstractC64162vT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C52122Sr c52122Sr) {
        boolean z;
        boolean z2;
        boolean z3;
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Boolean boolValueOf = Boolean.valueOf(this.A02);
            Boolean boolValueOf2 = Boolean.valueOf(this.A03);
            Boolean boolValueOf3 = Boolean.valueOf(this.A01);
            C142506lZ c142506lZ = (C142506lZ) objArr[0];
            int iA01 = AnonymousClass001.A01(objArr[1]);
            C22423AlN c22423AlN = (C22423AlN) objArr[2];
            C22423AlN c22423AlN2 = (C22423AlN) objArr[3];
            C22423AlN c22423AlN3 = (C22423AlN) objArr[4];
            C24750yX.A0G(c142506lZ, 4);
            AbstractC22361AkM.A0z(6, c22423AlN, c22423AlN2, c22423AlN3);
            Integer numValueOf = Integer.valueOf(iA01);
            Iterator it = c142506lZ.A03().iterator();
            boolean z4 = false;
            if (iA01 == 1 && it.hasNext()) {
                boolean zA00 = c22423AlN.A00((GalleryMediaItem) it.next());
                z = true;
                if (!zA00) {
                }
            } else {
                z = false;
            }
            if (boolValueOf == null || !C24750yX.areEqual(Boolean.valueOf(z), boolValueOf)) {
                boolValueOf = Boolean.valueOf(z);
            }
            if (iA01 > 0) {
                z2 = c142506lZ.A05(c22423AlN3);
            }
            if (boolValueOf2 == null || !C24750yX.areEqual(Boolean.valueOf(z2), boolValueOf2)) {
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (z) {
                z3 = z2 ? false : true;
            }
            if (iA01 > 0 && z3 && c142506lZ.A05(c22423AlN2)) {
                z4 = true;
            }
            if (boolValueOf3 == null || !C24750yX.areEqual(Boolean.valueOf(z4), boolValueOf3)) {
                boolValueOf3 = Boolean.valueOf(z4);
            }
            this.A02 = boolValueOf.booleanValue();
            this.A03 = boolValueOf2.booleanValue();
            this.A01 = boolValueOf3.booleanValue();
            this.A00 = numValueOf.intValue();
        }
    }
}
