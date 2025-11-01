package p000X;

import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.5Cy */
/* loaded from: classes4.dex */
public final class C109815Cy implements E7D {
    public final int A00;
    public final PicSquare A01;
    public final String A02;

    public C109815Cy(PicSquare picSquare, String str, int i) {
        this.A01 = picSquare;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(e7d, 0), C109815Cy.class)) {
            return false;
        }
        PicSquare picSquare = this.A01;
        if (picSquare == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList<PicSquareUrlWithSize> immutableList = picSquare.mPicSquareUrlsWithSizes;
        C24750yX.A0C(immutableList);
        PicSquare picSquare2 = ((C109815Cy) e7d).A01;
        if (picSquare2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList<PicSquareUrlWithSize> immutableList2 = picSquare2.mPicSquareUrlsWithSizes;
        C24750yX.A0C(immutableList2);
        if (immutableList.size() != immutableList2.size()) {
            return false;
        }
        Iterable iterableA1J = AbstractC16250gj.A1J(immutableList);
        if (!(iterableA1J instanceof Collection) || !((Collection) iterableA1J).isEmpty()) {
            Iterator it = iterableA1J.iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                if (!C24750yX.areEqual(((PicSquareUrlWithSize) AbstractC93744aC.A0g(immutableList, iA00)).url, ((PicSquareUrlWithSize) AbstractC93744aC.A0g(immutableList2, iA00)).url)) {
                    return false;
                }
            }
        }
        return true;
    }
}
