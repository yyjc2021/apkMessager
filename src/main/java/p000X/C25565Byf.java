package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.List;

/* renamed from: X.Byf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25565Byf extends AbstractC64162vT {

    @Comparable(type = 13)
    public String A00;

    @Comparable(type = 5)
    public List A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            List list = this.A01;
            c1287464t.A00 = list;
            Boolean bool = (Boolean) objArr[0];
            boolean zBooleanValue = bool.booleanValue();
            if (list != null) {
                if (zBooleanValue) {
                    if (!list.contains("gaming_user_picture")) {
                        list.add("gaming_user_picture");
                    }
                } else if (list.contains("gaming_user_picture")) {
                    list.remove("gaming_user_picture");
                }
            }
            this.A02 = bool.booleanValue();
        } else {
            if (i != 1) {
                if (i == 2) {
                    String str = (String) objArr[0];
                    C24750yX.A0G(str, 1);
                    this.A00 = str;
                    return;
                }
                return;
            }
            c1287464t = new C1287464t();
            List list2 = this.A01;
            c1287464t.A00 = list2;
            Object obj = objArr[0];
            boolean zA1b = AbstractC165617oR.A1b(objArr, 1);
            if (list2 != null) {
                if (zA1b) {
                    if (!list2.contains(obj)) {
                        list2.add(obj);
                    }
                } else if (list2.contains(obj)) {
                    list2.remove(obj);
                }
            }
        }
        this.A01 = (List) c1287464t.A00;
    }
}
