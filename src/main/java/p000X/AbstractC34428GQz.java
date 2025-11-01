package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteResult;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.GQz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34428GQz {
    public static final int A00(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        int i = 0;
        while (c4ggA0e.hasNext()) {
            i += ((ViewerPollVoteResult) c4ggA0e.next()).A01;
        }
        return i;
    }

    public static final EJK A01(InterfaceC36408HRi interfaceC36408HRi) {
        C24750yX.A0G(interfaceC36408HRi, 0);
        ImmutableList immutableListAoa = interfaceC36408HRi.Aoa();
        C24750yX.A0C(immutableListAoa);
        Iterator it = AbstractC33169Fl6.A00(immutableListAoa, "StoryOverlayPollSticker").iterator();
        while (it.hasNext()) {
            EJK ejk = (EJK) it.next();
            String strA0x = ejk.A0x();
            if ("TWO_OPTION_COMBINED".equals(strA0x) || "IG_TWO_OPTION_COMBINED".equals(strA0x) || "TWO_OPTION_COMBINED_V2".equals(strA0x)) {
                return ejk;
            }
        }
        throw AnonymousClass001.A0L("Do not call this method if you haven't validated data exists");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public static final ImmutableList A02(C58462jc c58462jc, int i, boolean z) {
        ImmutableList.Builder builderA0i = ECI.A0i(c58462jc);
        ImmutableList immutableListA1K = c58462jc.A1K(-892168674, 333599975);
        int size = immutableListA1K.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iA1P = AnonymousClass001.A1P(i, i2);
            if (z) {
                iA1P = 0;
            }
            int intValue = ((TreeJNI) immutableListA1K.get(i2)).getIntValue(2082975610) + iA1P;
            ViewerPollVoteResult viewerPollVoteResult = new ViewerPollVoteResult();
            viewerPollVoteResult.A00 = i2;
            viewerPollVoteResult.A01 = intValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builderA0i.add((Object) viewerPollVoteResult);
        }
        return C1C4.A01(builderA0i);
    }

    public static final void A03(View view, float f) {
        C24750yX.A0G(view, 0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(9));
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.weight = f;
        view.setLayoutParams(layoutParams2);
    }
}
