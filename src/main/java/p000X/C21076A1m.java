package p000X;

import android.net.Uri;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.A1m, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21076A1m {
    public RelativeLayout A00;
    public boolean A01;
    public final C8AL A02;
    public final Map A03 = C18N.A10();
    public final ScaleAnimation A04;
    public final ScaleAnimation A05;

    public C21076A1m(C8AL c8al) {
        this.A02 = c8al;
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.2f, 1.0f, 1.2f, 1, 0.5f, 1, 1.0f);
        this.A05 = scaleAnimation;
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.2f, 1.0f, 1.2f, 1.0f, 1, 0.5f, 1, 1.0f);
        this.A04 = scaleAnimation2;
        A00(this, true);
        scaleAnimation.setDuration(450L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setInterpolator(new A8L());
        scaleAnimation2.setDuration(450L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation2.setInterpolator(new A8L());
    }

    public static final void A00(C21076A1m c21076A1m, boolean z) {
        ImageView imageView;
        ScaleAnimation scaleAnimation;
        C9YW c9yw = c21076A1m.A01 ? C9YW.A05 : C9YW.A03;
        Iterator itA12 = AnonymousClass001.A12(c21076A1m.A03);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (entryA13.getKey() == c9yw || entryA13.getKey() == C9YW.A02) {
                ((C200099dC) entryA13.getValue()).A00.setAlpha(1.0f);
                C6F9 c6f9 = ((C200099dC) entryA13.getValue()).A01;
                if (z) {
                    if (c6f9 != null) {
                        c6f9.stop();
                    }
                    imageView = ((C200099dC) entryA13.getValue()).A00;
                    scaleAnimation = c21076A1m.A04;
                } else {
                    if (c6f9 != null) {
                        c6f9.start();
                    }
                    imageView = ((C200099dC) entryA13.getValue()).A00;
                    scaleAnimation = c21076A1m.A05;
                }
                imageView.startAnimation(scaleAnimation);
            } else {
                ((C200099dC) entryA13.getValue()).A00.setAlpha(0.0f);
                C6F9 c6f92 = ((C200099dC) entryA13.getValue()).A01;
                if (c6f92 != null) {
                    c6f92.stop();
                }
            }
        }
    }

    public final void A01(RelativeLayout relativeLayout) {
        this.A00 = relativeLayout;
        C9YW c9yw = C9YW.A02;
        C8AL c8al = this.A02;
        String str = c8al.A03;
        C03R c03rA17 = C18N.A17(c9yw, str != null ? C0C4.A04(str) : null);
        C9YW c9yw2 = C9YW.A05;
        String str2 = c8al.A02;
        C03R c03rA172 = C18N.A17(c9yw2, str2 != null ? C0C4.A04(str2) : null);
        C9YW c9yw3 = C9YW.A03;
        String str3 = c8al.A05;
        C03R c03rA173 = C18N.A17(c9yw3, str3 != null ? C0C4.A04(str3) : null);
        C9YW c9yw4 = C9YW.A06;
        String str4 = c8al.A01;
        C03R c03rA174 = C18N.A17(c9yw4, str4 != null ? C0C4.A04(str4) : null);
        C9YW c9yw5 = C9YW.A04;
        String str5 = c8al.A04;
        Iterator itA12 = AnonymousClass001.A12(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, C18N.A17(c9yw5, str5 != null ? C0C4.A04(str5) : null)));
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            RelativeLayout relativeLayout2 = this.A00;
            if (relativeLayout2 == null) {
                throw AnonymousClass001.A0O();
            }
            ImageView imageView = (ImageView) relativeLayout2.findViewById(((C9YW) entryA13.getKey()).viewId);
            Map map = this.A03;
            Object key = entryA13.getKey();
            C24750yX.A0F(imageView);
            C24750yX.A0G(imageView, 1);
            C200099dC c200099dC = new C200099dC();
            c200099dC.A00 = imageView;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(key, c200099dC);
            C189468wC c189468wC = new C189468wC(entryA13, this, 5);
            Uri uri = (Uri) entryA13.getValue();
            if (uri == null) {
                return;
            }
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0J = true;
            AbstractC1286864n.A00(uri, imageView, c189468wC, new C53F(c53gA0E), "FbAvatarPosePreviewController");
        }
    }
}
