package p000X;

import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.p010ui.keyboard.SoftInputDetectingFrameLayout;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import java.util.List;

/* loaded from: classes8.dex */
public final class KH6 implements InterfaceC44536KyI {
    public final FbUserSession A00;
    public final /* synthetic */ TextStylesLayout A01;

    public KH6(FbUserSession fbUserSession, TextStylesLayout textStylesLayout) {
        this.A01 = textStylesLayout;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV8() {
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV9(int i) {
        TextStylesLayout textStylesLayout = this.A01;
        List list = TextStylesLayout.A0F;
        if (i != textStylesLayout.A00) {
            CVA(i);
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CVA(int i) {
        TextStylesLayout textStylesLayout = this.A01;
        List list = TextStylesLayout.A0F;
        textStylesLayout.A00 = i;
        ViewParent parent = textStylesLayout.getParent();
        while (true) {
            if (parent == null) {
                break;
            }
            if (parent instanceof SoftInputDetectingFrameLayout) {
                i -= ((C131596Hk) C28231Dh.A01(textStylesLayout.getContext(), 67679)).A00;
                break;
            }
            parent = parent.getParent();
        }
        if (textStylesLayout.A08) {
            HTD htd = (HTD) C272118f.A01(67301);
            i = (i + C43411vV.A00(textStylesLayout.getResources())) - (htd.A05() - ((htd.A07() * 16) / 9));
        }
        textStylesLayout.setPadding(textStylesLayout.getPaddingLeft(), textStylesLayout.getPaddingTop(), textStylesLayout.getPaddingRight(), i);
        textStylesLayout.invalidate();
    }
}
