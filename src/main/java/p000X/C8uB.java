package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.8uB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8uB extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public VideoPlayerParams A01;

    public C8uB() {
        super("VideoDurationPluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        final String strA0O = c41681s6.A0O();
        final VideoPlayerParams videoPlayerParams = this.A01;
        Object obj = new Object(videoPlayerParams, strA0O) { // from class: X.8uE
            public final VideoPlayerParams A00;
            public final String A01;

            {
                this.A01 = strA0O;
                this.A00 = videoPlayerParams;
            }

            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C8uE)) {
                        C8uE c8uE = (C8uE) obj2;
                        if (C24750yX.areEqual(this.A01, c8uE.A01)) {
                            VideoPlayerParams videoPlayerParams2 = this.A00;
                            VideoPlayerParams videoPlayerParams3 = c8uE.A00;
                            if (videoPlayerParams2 != null) {
                                if (!videoPlayerParams2.equals(videoPlayerParams3)) {
                                }
                            } else if (videoPlayerParams3 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return AbstractC165637oT.A06(this, this.A01, this.A00);
            }
        };
        String strA00 = (String) c41681s6.A0N(obj, strA0O, 0);
        if (strA00 == null) {
            VideoPlayerParams videoPlayerParams2 = this.A01;
            C24750yX.A0G(videoPlayerParams2, 0);
            C273418w c273418wA00 = C273518x.A00(101334);
            int i = videoPlayerParams2.A0O;
            strA00 = i > 0 ? ((C36480HUx) C273418w.A0D(c273418wA00)).A00(i) : "";
            c41681s6.A0U(obj, strA00, strA0O, 0);
        }
        if (!C18N.A1X(C1CO.A0B(this.A00, 2), 36326094655478703L)) {
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, strA00, 0);
            c2imA0h.A2o(-1);
            c2imA0h.A2i(13.0f);
            c2imA0h.A0t(8.0f);
            c2imA0h.A0r(8.0f);
            return c2imA0h.A2N();
        }
        float f = C18O.A08(c41681s6.A0C).density * 16.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(1711276032);
        gradientDrawable.setCornerRadius(f);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A10(10.0f);
        c26uA00.A11(3.0f);
        c26uA00.A0t(8.0f);
        c26uA00.A0r(8.0f);
        c26uA00.A1Q(gradientDrawable);
        c26uA00.A2U();
        C2IM c2imA0h2 = AbstractC165607oQ.A0h(c41681s6, strA00, 0);
        c2imA0h2.A2o(-1);
        c2imA0h2.A2i(13.0f);
        c26uA00.A2O(c2imA0h2);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
