package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;

/* renamed from: X.3nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79753nB extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C79753nB() {
        super("InboxUnitFolderIcon");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        EnumC34131dQ enumC34131dQ = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(enumC34131dQ, 3);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        int iA00 = C0CS.A00(context, 10.0f);
        int iA002 = C0CS.A00(context, 3.0f);
        float[] fArr = new float[8];
        Arrays.fill(fArr, iA00);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setPadding(new Rect());
        shapeDrawable.getPaint().setColor(migColorScheme.BCJ());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, c45761zk.A0B(enumC34131dQ, EnumC45771zl.SIZE_32, migColorScheme.B7P())});
        layerDrawable.setLayerInset(1, iA002, iA002, iA002, iA002);
        C24750yX.A0G(C79793nF.A03, 3);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(layerDrawable);
        c49312FhA05.A0p(56.0f);
        c49312FhA05.A0a(56.0f);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
