package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.List;

/* renamed from: X.9Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197079Qa extends AbstractC64162vT {

    @Comparable(type = 13)
    public MediaResource A00;

    @Comparable(type = 13)
    public EnumC139026fD A01;

    @Comparable(type = 5)
    public List A02;

    @Comparable(type = 3)
    public boolean A03;

    @Comparable(type = 3)
    public boolean A04;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            EnumC139026fD enumC139026fD = (EnumC139026fD) objArr[0];
            C24750yX.A0G(enumC139026fD, 2);
            this.A01 = enumC139026fD;
            this.A00 = null;
            return;
        }
        if (i == 1) {
            this.A04 = AbstractC165617oR.A1b(objArr, 0);
        } else if (i == 2) {
            this.A02 = (List) objArr[0];
        } else if (i == 3) {
            this.A03 = AbstractC165617oR.A1b(objArr, 0);
        }
    }
}
