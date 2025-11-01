package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IkD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39240IkD extends HTS implements CallerContextable {
    public static final String __redex_internal_original_name = "ServerDrivenTextComponentView";
    public ViewGroup A00;

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ad A[LOOP:0: B:19:0x00a7->B:21:0x00ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C38021I4o c38021I4o, C39240IkD c39240IkD, int i) {
        Resources resources;
        int i2;
        boolean zEquals;
        int i3;
        C4GG c4ggA0T;
        ImmutableList immutableListA0c;
        c39240IkD.setContentView(C01932._name_removed__res_0x7f1e05d9);
        TextView textViewA08 = ECG.A08(c39240IkD, R.id._name_removed__res_0x7f0b16b1);
        FacepileView facepileView = (FacepileView) AbstractC07540Bh.A02(c39240IkD, R.id._name_removed__res_0x7f0b0806);
        Context context = c39240IkD.getContext();
        c39240IkD.A00 = AbstractC36436HSr.A0O(c39240IkD, R.id._name_removed__res_0x7f0b0a27);
        textViewA08.setText(c38021I4o.A0k());
        textViewA08.setTextColor(i);
        String strA0v = c38021I4o.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextSize", 3530753);
        Preconditions.checkNotNull(strA0v);
        int iHashCode = strA0v.hashCode();
        if (iHashCode == -2024701067) {
            resources = context.getResources();
            i2 = C01882._name_removed__res_0x7f190017;
        } else if (iHashCode != 72205083) {
            if (iHashCode == 79011047 && strA0v.equals("SMALL")) {
                resources = context.getResources();
                i2 = C01882._name_removed__res_0x7f190030;
            }
        } else if (strA0v.equals("LARGE")) {
            resources = context.getResources();
            i2 = C01882._name_removed__res_0x7f1900c6;
        }
        float dimension = resources.getDimension(i2);
        int i4 = 0;
        textViewA08.setTextSize(0, dimension);
        String strA0v2 = c38021I4o.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextAlignment", 1767875043);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textViewA08.getLayoutParams();
        int iHashCode2 = strA0v2.hashCode();
        if (iHashCode2 != 2332679) {
            if (iHashCode2 == 77974012) {
                zEquals = strA0v2.equals("RIGHT");
                i3 = 5;
            }
            i3 = 17;
            layoutParams.gravity = i3;
            textViewA08.setGravity(i3);
            textViewA08.setLayoutParams(layoutParams);
            c4ggA0T = AbstractC36440HSv.A0T(c38021I4o, C58462jc.class, -1185250696, -1976524837);
            while (c4ggA0T.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0T);
                FbDraweeView fbDraweeView = new FbDraweeView(context);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                int i5 = (int) dimension;
                ((ViewGroup.LayoutParams) layoutParams2).width = i5;
                ((ViewGroup.LayoutParams) layoutParams2).height = i5;
                layoutParams2.setMarginEnd((int) AbstractC36436HSr.A01(context.getResources()));
                fbDraweeView.setLayoutParams(layoutParams2);
                fbDraweeView.A08(Uri.parse(ht4A0V.A0n()), CallerContext.A06(C39240IkD.class));
                fbDraweeView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                c39240IkD.A00.addView(fbDraweeView);
            }
            immutableListA0c = c38021I4o.A0c(549161688, C58462jc.class, 586330597);
            if (immutableListA0c.isEmpty()) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    HT4 ht4 = (HT4) AbstractC93734aB.A0V(it).A0P(C58462jc.class, 1783784169);
                    if (ht4 != null) {
                        builderA0x.add((Object) ht4.A0n());
                    }
                }
                ImmutableList immutableListBuild = builderA0x.build();
                facepileView.A06(immutableListBuild.subList(0, immutableListBuild.size() > 5 ? 4 : immutableListBuild.size()));
                int size = immutableListBuild.size();
                if (facepileView.A01 != size) {
                    facepileView.A01 = size;
                    facepileView.requestLayout();
                    facepileView.invalidate();
                }
                int i6 = (int) dimension;
                if (facepileView.A07 != i6) {
                    facepileView.A07 = i6;
                    facepileView.requestLayout();
                    facepileView.invalidate();
                }
            } else {
                i4 = 8;
            }
            facepileView.setVisibility(i4);
        }
        zEquals = strA0v2.equals("LEFT");
        i3 = 3;
        if (!zEquals) {
            i3 = 17;
        }
        layoutParams.gravity = i3;
        textViewA08.setGravity(i3);
        textViewA08.setLayoutParams(layoutParams);
        c4ggA0T = AbstractC36440HSv.A0T(c38021I4o, C58462jc.class, -1185250696, -1976524837);
        while (c4ggA0T.hasNext()) {
        }
        immutableListA0c = c38021I4o.A0c(549161688, C58462jc.class, 586330597);
        if (immutableListA0c.isEmpty()) {
        }
        facepileView.setVisibility(i4);
    }
}
