package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.litho.annotations.Comparable;
import java.util.List;

/* renamed from: X.Byq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25576Byq extends AbstractC64162vT {

    @Comparable(type = 13)
    public SpannableString A00;

    @Comparable(type = 13)
    public String A01;

    @Comparable(type = 5)
    public List A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Object obj = objArr[0];
            Context context = (Context) objArr[1];
            BOE boe = (BOE) objArr[2];
            List list = (List) objArr[3];
            String str = (String) objArr[4];
            boolean zA1b = AbstractC165617oR.A1b(objArr, 5);
            C24750yX.A0G(obj, 4);
            C24750yX.A0G(context, 5);
            AbstractC22361AkM.A0z(6, boe, list, str);
            this.A00 = AbstractC26355Cc7.A00(context, boe, str, list, zA1b);
            this.A03 = zA1b;
            this.A02 = list;
            this.A01 = str;
        }
    }
}
