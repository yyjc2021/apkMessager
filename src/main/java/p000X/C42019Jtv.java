package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.fbui.popover.PopoverViewFlipper;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.lang.ref.WeakReference;

/* renamed from: X.Jtv */
/* loaded from: classes8.dex */
public class C42019Jtv {
    public static final Rect A0e = AbstractC36435HSq.A0Y();
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public Context A0F;
    public ViewTreeObserver.OnPreDrawListener A0G;
    public WindowManager A0H;
    public PopoverViewFlipper A0I;
    public C37303Hms A0J;
    public InterfaceC44228KtA A0K;
    public InterfaceC44229KtB A0L;
    public C27534Cwq A0M;
    public WeakReference A0P;
    public boolean A0R;
    public boolean A0S;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public final Rect A0b = AbstractC36435HSq.A0Y();
    public boolean A0T = true;
    public CharSequence A0N = "";
    public int A0E = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
    public boolean A0Q = true;
    public Integer A0O = C0RG.A01;
    public final Runnable A0c = new KR1(this);
    public final JV8 A0d = new JV8(this);

    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C42019Jtv(Context context, int i) {
        if (i == 1) {
            i = C01942._name_removed__res_0x7f1f04be;
        } else if (i == 2) {
            i = C01942._name_removed__res_0x7f1f04b8;
        } else if (i < 16777216) {
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040acd, typedValueA0g, true);
            i = typedValueA0g.resourceId;
            if (i == 0) {
            }
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        this.A0F = contextThemeWrapper;
        Object systemService = contextThemeWrapper.getSystemService("window");
        C06D.A02(systemService);
        this.A0H = (WindowManager) systemService;
        this.A00 = 0.4f;
        this.A0S = false;
        this.A0Z = false;
        this.A0W = true;
        this.A0X = false;
        this.A0R = false;
        this.A0V = false;
        this.A0a = false;
        Resources resources = this.A0F.getResources();
        this.A01 = resources.getDimensionPixelSize(2132344837);
        this.A06 = resources.getDimensionPixelSize(2132344837);
        A04(this);
        int iA06 = A06();
        this.A0B = iA06;
        this.A0U = iA06 == 0;
    }

    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0841: IF  (r16 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:1120:0x085d, block:B:1116:0x0841 */
    /* JADX WARN: Removed duplicated region for block: B:1004:0x064b A[Catch: BadTokenException -> 0x0840, TryCatch #0 {BadTokenException -> 0x0840, blocks: (B:753:0x0002, B:755:0x0023, B:756:0x002b, B:758:0x002f, B:759:0x0033, B:761:0x0037, B:762:0x003d, B:764:0x0051, B:765:0x0053, B:767:0x0057, B:770:0x0067, B:771:0x006e, B:772:0x006f, B:775:0x0085, B:777:0x00f3, B:778:0x00f7, B:780:0x00fb, B:781:0x00ff, B:783:0x0127, B:785:0x012d, B:790:0x0138, B:792:0x0141, B:795:0x017a, B:797:0x0180, B:799:0x018b, B:800:0x018d, B:802:0x01bb, B:804:0x01bf, B:806:0x01c3, B:1072:0x0777, B:1075:0x07a8, B:1077:0x07ae, B:1079:0x07b4, B:1081:0x07b8, B:1083:0x07bc, B:1084:0x07c3, B:1085:0x07ca, B:1087:0x07ce, B:1089:0x07d4, B:1091:0x07de, B:1092:0x07f6, B:1094:0x07fe, B:1095:0x0802, B:1096:0x0808, B:1098:0x080c, B:1099:0x0810, B:1102:0x081a, B:1104:0x0822, B:1106:0x0828, B:1108:0x082c, B:1110:0x0833, B:1112:0x0837, B:805:0x01c1, B:794:0x015e, B:828:0x0338, B:807:0x01cd, B:809:0x01d1, B:1074:0x0785, B:812:0x023e, B:814:0x0244, B:815:0x0248, B:817:0x024c, B:819:0x0253, B:821:0x0311, B:822:0x0313, B:824:0x0317, B:825:0x0319, B:830:0x033e, B:832:0x0364, B:834:0x0368, B:835:0x036a, B:842:0x037b, B:845:0x0389, B:847:0x0397, B:852:0x03a7, B:854:0x03ac, B:856:0x03b0, B:858:0x03b6, B:864:0x03c6, B:868:0x03d2, B:870:0x03dc, B:872:0x03e8, B:874:0x03ec, B:876:0x03f0, B:879:0x03f5, B:881:0x0407, B:886:0x0419, B:887:0x041b, B:889:0x0421, B:898:0x0442, B:900:0x044e, B:901:0x0451, B:903:0x045e, B:904:0x0461, B:892:0x042e, B:895:0x0436, B:907:0x0471, B:1068:0x0760, B:1070:0x0766, B:1071:0x076c, B:1073:0x0780, B:1067:0x0757, B:867:0x03cc, B:860:0x03bc, B:862:0x03c2, B:850:0x03a0, B:844:0x0385, B:843:0x0381, B:839:0x0373, B:840:0x0376, B:831:0x0352, B:908:0x047a, B:911:0x04ef, B:914:0x04f7, B:916:0x0505, B:918:0x051c, B:919:0x0524, B:921:0x052a, B:922:0x052e, B:924:0x053a, B:925:0x053e, B:927:0x054b, B:929:0x0553, B:933:0x0560, B:935:0x0567, B:937:0x056b, B:942:0x0574, B:951:0x0587, B:957:0x0591, B:959:0x0595, B:960:0x0597, B:964:0x05a2, B:967:0x05b2, B:969:0x05b9, B:970:0x05bb, B:972:0x05c8, B:974:0x05d0, B:998:0x063c, B:1013:0x066f, B:1015:0x0679, B:1016:0x0685, B:1018:0x0689, B:1021:0x0697, B:1026:0x06a6, B:1029:0x06ac, B:1031:0x06b3, B:1032:0x06b7, B:1039:0x06cc, B:1056:0x0707, B:1058:0x0717, B:1060:0x071b, B:1062:0x071f, B:1063:0x0737, B:1064:0x073e, B:1066:0x0742, B:1033:0x06b9, B:1036:0x06bf, B:1038:0x06c6, B:1024:0x06a2, B:1040:0x06d3, B:1043:0x06da, B:1045:0x06e1, B:1048:0x06e6, B:1053:0x06f4, B:1054:0x06fc, B:1051:0x06ec, B:1002:0x0647, B:1004:0x064b, B:1006:0x0651, B:1010:0x0663, B:1055:0x0700, B:977:0x05dd, B:979:0x05e1, B:980:0x05e3, B:984:0x05ef, B:986:0x05f7, B:987:0x05f9, B:989:0x0606, B:991:0x060e, B:992:0x0617, B:994:0x062e), top: B:1121:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:1033:0x06b9 A[Catch: BadTokenException -> 0x0840, TryCatch #0 {BadTokenException -> 0x0840, blocks: (B:753:0x0002, B:755:0x0023, B:756:0x002b, B:758:0x002f, B:759:0x0033, B:761:0x0037, B:762:0x003d, B:764:0x0051, B:765:0x0053, B:767:0x0057, B:770:0x0067, B:771:0x006e, B:772:0x006f, B:775:0x0085, B:777:0x00f3, B:778:0x00f7, B:780:0x00fb, B:781:0x00ff, B:783:0x0127, B:785:0x012d, B:790:0x0138, B:792:0x0141, B:795:0x017a, B:797:0x0180, B:799:0x018b, B:800:0x018d, B:802:0x01bb, B:804:0x01bf, B:806:0x01c3, B:1072:0x0777, B:1075:0x07a8, B:1077:0x07ae, B:1079:0x07b4, B:1081:0x07b8, B:1083:0x07bc, B:1084:0x07c3, B:1085:0x07ca, B:1087:0x07ce, B:1089:0x07d4, B:1091:0x07de, B:1092:0x07f6, B:1094:0x07fe, B:1095:0x0802, B:1096:0x0808, B:1098:0x080c, B:1099:0x0810, B:1102:0x081a, B:1104:0x0822, B:1106:0x0828, B:1108:0x082c, B:1110:0x0833, B:1112:0x0837, B:805:0x01c1, B:794:0x015e, B:828:0x0338, B:807:0x01cd, B:809:0x01d1, B:1074:0x0785, B:812:0x023e, B:814:0x0244, B:815:0x0248, B:817:0x024c, B:819:0x0253, B:821:0x0311, B:822:0x0313, B:824:0x0317, B:825:0x0319, B:830:0x033e, B:832:0x0364, B:834:0x0368, B:835:0x036a, B:842:0x037b, B:845:0x0389, B:847:0x0397, B:852:0x03a7, B:854:0x03ac, B:856:0x03b0, B:858:0x03b6, B:864:0x03c6, B:868:0x03d2, B:870:0x03dc, B:872:0x03e8, B:874:0x03ec, B:876:0x03f0, B:879:0x03f5, B:881:0x0407, B:886:0x0419, B:887:0x041b, B:889:0x0421, B:898:0x0442, B:900:0x044e, B:901:0x0451, B:903:0x045e, B:904:0x0461, B:892:0x042e, B:895:0x0436, B:907:0x0471, B:1068:0x0760, B:1070:0x0766, B:1071:0x076c, B:1073:0x0780, B:1067:0x0757, B:867:0x03cc, B:860:0x03bc, B:862:0x03c2, B:850:0x03a0, B:844:0x0385, B:843:0x0381, B:839:0x0373, B:840:0x0376, B:831:0x0352, B:908:0x047a, B:911:0x04ef, B:914:0x04f7, B:916:0x0505, B:918:0x051c, B:919:0x0524, B:921:0x052a, B:922:0x052e, B:924:0x053a, B:925:0x053e, B:927:0x054b, B:929:0x0553, B:933:0x0560, B:935:0x0567, B:937:0x056b, B:942:0x0574, B:951:0x0587, B:957:0x0591, B:959:0x0595, B:960:0x0597, B:964:0x05a2, B:967:0x05b2, B:969:0x05b9, B:970:0x05bb, B:972:0x05c8, B:974:0x05d0, B:998:0x063c, B:1013:0x066f, B:1015:0x0679, B:1016:0x0685, B:1018:0x0689, B:1021:0x0697, B:1026:0x06a6, B:1029:0x06ac, B:1031:0x06b3, B:1032:0x06b7, B:1039:0x06cc, B:1056:0x0707, B:1058:0x0717, B:1060:0x071b, B:1062:0x071f, B:1063:0x0737, B:1064:0x073e, B:1066:0x0742, B:1033:0x06b9, B:1036:0x06bf, B:1038:0x06c6, B:1024:0x06a2, B:1040:0x06d3, B:1043:0x06da, B:1045:0x06e1, B:1048:0x06e6, B:1053:0x06f4, B:1054:0x06fc, B:1051:0x06ec, B:1002:0x0647, B:1004:0x064b, B:1006:0x0651, B:1010:0x0663, B:1055:0x0700, B:977:0x05dd, B:979:0x05e1, B:980:0x05e3, B:984:0x05ef, B:986:0x05f7, B:987:0x05f9, B:989:0x0606, B:991:0x060e, B:992:0x0617, B:994:0x062e), top: B:1121:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:1058:0x0717 A[Catch: BadTokenException -> 0x0840, TryCatch #0 {BadTokenException -> 0x0840, blocks: (B:753:0x0002, B:755:0x0023, B:756:0x002b, B:758:0x002f, B:759:0x0033, B:761:0x0037, B:762:0x003d, B:764:0x0051, B:765:0x0053, B:767:0x0057, B:770:0x0067, B:771:0x006e, B:772:0x006f, B:775:0x0085, B:777:0x00f3, B:778:0x00f7, B:780:0x00fb, B:781:0x00ff, B:783:0x0127, B:785:0x012d, B:790:0x0138, B:792:0x0141, B:795:0x017a, B:797:0x0180, B:799:0x018b, B:800:0x018d, B:802:0x01bb, B:804:0x01bf, B:806:0x01c3, B:1072:0x0777, B:1075:0x07a8, B:1077:0x07ae, B:1079:0x07b4, B:1081:0x07b8, B:1083:0x07bc, B:1084:0x07c3, B:1085:0x07ca, B:1087:0x07ce, B:1089:0x07d4, B:1091:0x07de, B:1092:0x07f6, B:1094:0x07fe, B:1095:0x0802, B:1096:0x0808, B:1098:0x080c, B:1099:0x0810, B:1102:0x081a, B:1104:0x0822, B:1106:0x0828, B:1108:0x082c, B:1110:0x0833, B:1112:0x0837, B:805:0x01c1, B:794:0x015e, B:828:0x0338, B:807:0x01cd, B:809:0x01d1, B:1074:0x0785, B:812:0x023e, B:814:0x0244, B:815:0x0248, B:817:0x024c, B:819:0x0253, B:821:0x0311, B:822:0x0313, B:824:0x0317, B:825:0x0319, B:830:0x033e, B:832:0x0364, B:834:0x0368, B:835:0x036a, B:842:0x037b, B:845:0x0389, B:847:0x0397, B:852:0x03a7, B:854:0x03ac, B:856:0x03b0, B:858:0x03b6, B:864:0x03c6, B:868:0x03d2, B:870:0x03dc, B:872:0x03e8, B:874:0x03ec, B:876:0x03f0, B:879:0x03f5, B:881:0x0407, B:886:0x0419, B:887:0x041b, B:889:0x0421, B:898:0x0442, B:900:0x044e, B:901:0x0451, B:903:0x045e, B:904:0x0461, B:892:0x042e, B:895:0x0436, B:907:0x0471, B:1068:0x0760, B:1070:0x0766, B:1071:0x076c, B:1073:0x0780, B:1067:0x0757, B:867:0x03cc, B:860:0x03bc, B:862:0x03c2, B:850:0x03a0, B:844:0x0385, B:843:0x0381, B:839:0x0373, B:840:0x0376, B:831:0x0352, B:908:0x047a, B:911:0x04ef, B:914:0x04f7, B:916:0x0505, B:918:0x051c, B:919:0x0524, B:921:0x052a, B:922:0x052e, B:924:0x053a, B:925:0x053e, B:927:0x054b, B:929:0x0553, B:933:0x0560, B:935:0x0567, B:937:0x056b, B:942:0x0574, B:951:0x0587, B:957:0x0591, B:959:0x0595, B:960:0x0597, B:964:0x05a2, B:967:0x05b2, B:969:0x05b9, B:970:0x05bb, B:972:0x05c8, B:974:0x05d0, B:998:0x063c, B:1013:0x066f, B:1015:0x0679, B:1016:0x0685, B:1018:0x0689, B:1021:0x0697, B:1026:0x06a6, B:1029:0x06ac, B:1031:0x06b3, B:1032:0x06b7, B:1039:0x06cc, B:1056:0x0707, B:1058:0x0717, B:1060:0x071b, B:1062:0x071f, B:1063:0x0737, B:1064:0x073e, B:1066:0x0742, B:1033:0x06b9, B:1036:0x06bf, B:1038:0x06c6, B:1024:0x06a2, B:1040:0x06d3, B:1043:0x06da, B:1045:0x06e1, B:1048:0x06e6, B:1053:0x06f4, B:1054:0x06fc, B:1051:0x06ec, B:1002:0x0647, B:1004:0x064b, B:1006:0x0651, B:1010:0x0663, B:1055:0x0700, B:977:0x05dd, B:979:0x05e1, B:980:0x05e3, B:984:0x05ef, B:986:0x05f7, B:987:0x05f9, B:989:0x0606, B:991:0x060e, B:992:0x0617, B:994:0x062e), top: B:1121:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:931:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:953:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x058e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(View view, FbUserSession fbUserSession, C42019Jtv c42019Jtv, boolean z) {
        View view2;
        int measuredHeight;
        boolean z2;
        int i;
        int i2;
        int i3;
        Integer num;
        int intrinsicWidth;
        int intrinsicHeight;
        int i4;
        int paddingTop;
        Drawable drawable;
        int i5;
        Integer num2;
        PopoverViewFlipper popoverViewFlipper;
        Integer num3;
        int i6;
        IBinder iBinder;
        String str;
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.setTitle(c42019Jtv.A0N);
            layoutParams.type = c42019Jtv.A0E;
            int i7 = 262656;
            layoutParams.flags = 262656;
            int i8 = 262656;
            float f = c42019Jtv.A00;
            if (f > 0.0f) {
                i7 = 262658;
                layoutParams.flags = 262658;
                i8 = 262658;
            }
            if (!c42019Jtv.A0W) {
                i8 = i7 | 32;
                layoutParams.flags = i8;
            }
            if (!c42019Jtv.A0T) {
                layoutParams.flags = i8 | 131080;
            }
            layoutParams.softInputMode = 16;
            layoutParams.format = -2;
            layoutParams.dimAmount = f;
            layoutParams.x = 0;
            layoutParams.y = 0;
            IBinder windowToken = view.getWindowToken();
            if (windowToken != null) {
                layoutParams.token = windowToken;
            }
            if (c42019Jtv instanceof I04) {
                I04 i04 = (I04) c42019Jtv;
                C24750yX.A0G(fbUserSession, 0);
                ImageView imageView = i04.A06;
                if (imageView == null) {
                    str = "nubAbove";
                } else {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    String strA00 = AbstractC165597oP.A00(0);
                    C24750yX.A0K(layoutParams2, strA00);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
                    ImageView imageView2 = i04.A07;
                    if (imageView2 == null) {
                        str = "nubBelow";
                    } else {
                        AbstractC36437HSs.A0Z(imageView2, strA00).leftMargin = 0;
                        AbstractC36437HSs.A0Z(i04.A0I, strA00).leftMargin = 0;
                        int i9 = ((C42019Jtv) i04).A08;
                        int i10 = ((C42019Jtv) i04).A09;
                        int i11 = ((C42019Jtv) i04).A0A;
                        int i12 = ((C42019Jtv) i04).A07;
                        DisplayMetrics displayMetricsA0X = AbstractC36437HSs.A0X(view);
                        i04.A0J.measure(View.MeasureSpec.makeMeasureSpec((displayMetricsA0X.widthPixels - i9) - i10, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec((displayMetricsA0X.heightPixels - i11) - i12, Integer.MIN_VALUE));
                        int measuredWidth = i04.A0J.getMeasuredWidth();
                        measuredHeight = i04.A0J.getMeasuredHeight();
                        int height = view.getRootView().getHeight();
                        ((ViewGroup.LayoutParams) layoutParams).width = measuredWidth;
                        ((ViewGroup.LayoutParams) layoutParams).height = measuredHeight;
                        ViewGroup.LayoutParams layoutParams3 = i04.A0I.getLayoutParams();
                        C24750yX.A0K(layoutParams3, strA00);
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                        int[] iArr = new int[2];
                        view.getLocationInWindow(iArr);
                        int width = ((C42019Jtv) i04).A05;
                        if (width <= 0) {
                            width = view.getWidth();
                        }
                        int height2 = ((C42019Jtv) i04).A02;
                        if (height2 <= 0) {
                            height2 = view.getHeight();
                        }
                        int i13 = iArr[0] + ((C42019Jtv) i04).A03;
                        int i14 = iArr[1] + ((C42019Jtv) i04).A04;
                        int i15 = i13 + (width / 2);
                        Integer num4 = i04.A0O;
                        C24750yX.A0C(num4);
                        boolean zA1Z = AbstractC36437HSs.A1Z(measuredHeight, i14 - i11);
                        int i16 = i14 + height2;
                        boolean z3 = i16 + measuredHeight <= displayMetricsA0X.heightPixels - i12 && (num4 == C0RG.A01 || (num4 == C0RG.A00 && !zA1Z));
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0Z = AbstractC36437HSs.A0Z(i04.A0I, strA00);
                        iBinder = null;
                        if (z3) {
                            layoutParams.y = i16 - i04.A02;
                            layoutParams.windowAnimations = C01942._name_removed__res_0x7f1f02d7;
                            layoutParams4.gravity = 51;
                            layoutParams.gravity = 51;
                            imageView2.setVisibility(0);
                            imageView.setVisibility(4);
                            measuredHeight = 0;
                        } else {
                            if (zA1Z) {
                                layoutParams.y = (height - i14) - i04.A00;
                                layoutParams.windowAnimations = C01942._name_removed__res_0x7f1f02d6;
                                layoutParams4.gravity = 83;
                                layoutParams.gravity = 83;
                                imageView2.setVisibility(4);
                                imageView.setVisibility(0);
                                imageView2 = imageView;
                            }
                            layoutParams.token = iBinder;
                        }
                        int i17 = i15 - (measuredWidth / 2);
                        if (i17 >= i9) {
                            int i18 = i17 + measuredWidth;
                            int i19 = displayMetricsA0X.widthPixels - i10;
                            i9 = i17;
                            if (i18 > i19) {
                                i9 = i19 - measuredWidth;
                            }
                        }
                        ((ViewGroup.LayoutParams) layoutParams).width += i9;
                        marginLayoutParamsA0Z.leftMargin = i9;
                        i04.A0I.setLayoutParams(marginLayoutParamsA0Z);
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0Z2 = AbstractC36437HSs.A0Z(imageView2, strA00);
                        int i20 = i04.A01;
                        int i21 = i20 / 2;
                        marginLayoutParamsA0Z2.leftMargin = (i15 - i21) - i9;
                        int paddingLeft = I04.A00(i04).getPaddingLeft() / 2;
                        int paddingRight = I04.A00(i04).getPaddingRight() / 2;
                        int i22 = marginLayoutParamsA0Z2.leftMargin;
                        if (i22 < paddingLeft) {
                            marginLayoutParamsA0Z2.leftMargin = paddingLeft;
                            imageView2.setLayoutParams(marginLayoutParamsA0Z2);
                            popoverViewFlipper = i04.A0I;
                            i3 = marginLayoutParamsA0Z2.leftMargin + i21;
                            popoverViewFlipper.setPivotX(i3);
                            popoverViewFlipper.setPivotY(measuredHeight);
                        } else {
                            int i23 = measuredWidth - paddingRight;
                            if (i22 + i20 > i23) {
                                paddingLeft = i23 - i20;
                                marginLayoutParamsA0Z2.leftMargin = paddingLeft;
                            }
                            imageView2.setLayoutParams(marginLayoutParamsA0Z2);
                            popoverViewFlipper = i04.A0I;
                            i3 = marginLayoutParamsA0Z2.leftMargin + i21;
                            popoverViewFlipper.setPivotX(i3);
                            popoverViewFlipper.setPivotY(measuredHeight);
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            if (c42019Jtv instanceof I02) {
                I02 i02 = (I02) c42019Jtv;
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                view.getLocationInWindow(iArrA1Z);
                int i24 = iArrA1Z[0];
                int i25 = iArrA1Z[1];
                Context context = i02.A06;
                int iA06 = AbstractC36440HSv.A06(context);
                DisplayMetrics displayMetricsA0X2 = AbstractC36437HSs.A0X(view);
                i02.A0J.measure(View.MeasureSpec.makeMeasureSpec(displayMetricsA0X2.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayMetricsA0X2.heightPixels, Integer.MIN_VALUE));
                ImageView imageView3 = i02.A00;
                int measuredHeight2 = (imageView3.getMeasuredHeight() - imageView3.getDrawable().getIntrinsicHeight()) + iA06 + context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
                int measuredWidth2 = i02.A0J.getMeasuredWidth();
                int measuredHeight3 = i02.A0J.getMeasuredHeight();
                int iA0M = (i24 + AbstractC36435HSq.A0M(view)) - (measuredWidth2 / 2);
                int height3 = (view.getRootView().getHeight() - i25) - measuredHeight2;
                if (iA0M < 0) {
                    iA0M = 0;
                } else {
                    int i26 = iA0M + measuredWidth2;
                    int i27 = displayMetricsA0X2.widthPixels;
                    if (i26 > i27) {
                        iA0M = i27 - measuredWidth2;
                    }
                }
                layoutParams.gravity = 83;
                ((ViewGroup.LayoutParams) layoutParams).width = measuredWidth2;
                ((ViewGroup.LayoutParams) layoutParams).height = measuredHeight3;
                layoutParams.y = height3;
                layoutParams.x = iA0M;
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(imageView3);
                marginLayoutParamsA0i.leftMargin = ((i24 + AbstractC36435HSq.A0M(view)) - (iA0M + iA06)) - (imageView3.getMeasuredWidth() / 2);
                imageView3.setLayoutParams(marginLayoutParamsA0i);
            } else {
                if (c42019Jtv instanceof I01) {
                    I01 i01 = (I01) c42019Jtv;
                    if (i01.A05 != null) {
                        ViewGroup.LayoutParams layoutParams5 = i01.A0I.getLayoutParams();
                        String strA002 = AbstractC165597oP.A00(0);
                        C24750yX.A0K(layoutParams5, strA002);
                        ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = 0;
                        DisplayMetrics displayMetricsA0X3 = AbstractC36437HSs.A0X(view);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        int[] iArr3 = new int[2];
                        view.getLocationOnScreen(iArr3);
                        int[] iArr4 = {view.getWidth(), view.getHeight()};
                        int[] iArr5 = {iArr2[0] - iArr3[0], iArr2[1] - iArr3[1]};
                        C24750yX.A0F(displayMetricsA0X3);
                        C24750yX.A0G(displayMetricsA0X3, 3);
                        int i28 = ((C42019Jtv) i01).A08;
                        int i29 = i01.A09;
                        int i30 = i01.A0A;
                        int i31 = ((C42019Jtv) i01).A07;
                        int iA08 = AbstractC36435HSq.A08(((int) (((displayMetricsA0X3.widthPixels - i28) - i29) * 0.8f)) + i01.A0I.getPaddingLeft() + i01.A0I.getPaddingRight(), i01.A0B);
                        int i32 = displayMetricsA0X3.heightPixels;
                        int i33 = displayMetricsA0X3.widthPixels;
                        i01.A0J.measure(View.MeasureSpec.makeMeasureSpec(iA08, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec((i32 - i30) - i31, Integer.MIN_VALUE));
                        int measuredWidth3 = i01.A0J.getMeasuredWidth();
                        int measuredHeight4 = i01.A0J.getMeasuredHeight();
                        int paddingLeft2 = (measuredWidth3 - i01.A0I.getPaddingLeft()) - i01.A0I.getPaddingRight();
                        ((ViewGroup.LayoutParams) layoutParams).width = measuredWidth3;
                        ((ViewGroup.LayoutParams) layoutParams).height = measuredHeight4;
                        ViewGroup.LayoutParams layoutParams6 = i01.A0I.getLayoutParams();
                        C24750yX.A0K(layoutParams6, strA002);
                        ((FrameLayout.LayoutParams) layoutParams6).gravity = 51;
                        layoutParams.gravity = 51;
                        int i34 = ((C42019Jtv) i01).A05;
                        if (i34 <= 0) {
                            i34 = iArr4[0];
                        }
                        int i35 = ((C42019Jtv) i01).A02;
                        if (i35 <= 0) {
                            i35 = iArr4[1];
                        }
                        int i36 = iArr3[0] + ((C42019Jtv) i01).A03;
                        int i37 = iArr3[1] + ((C42019Jtv) i01).A04;
                        int i38 = i36 + (i34 / 2);
                        int i39 = i37 - i30;
                        int iMax = (int) Math.max(i39, ((i32 - i31) - i37) - i35);
                        if (iMax < i01.A0D + measuredHeight4) {
                            iBinder = null;
                            layoutParams.token = iBinder;
                        } else {
                            if (iMax == i39) {
                                layoutParams.y = (i37 - measuredHeight4) + i01.A0I.getPaddingBottom() + i01.A00 + iArr5[1];
                                num3 = C0RG.A0N;
                            } else {
                                layoutParams.y = (((i37 + i35) - i01.A0I.getPaddingTop()) - i01.A00) + iArr5[1];
                                num3 = C0RG.A0Y;
                            }
                            int i40 = i33 / 2;
                            Integer num5 = i38 == i40 ? C0RG.A0C : i38 <= i40 ? C0RG.A00 : C0RG.A01;
                            int iIntValue = num5.intValue();
                            int i41 = iIntValue != 2 ? iIntValue != 0 ? (i38 - paddingLeft2) + i01.A01 : i38 - i01.A01 : (i33 - measuredWidth3) / 2;
                            int i42 = i01.A01;
                            Integer num6 = C0RG.A00;
                            int i43 = i41 + paddingLeft2;
                            int i44 = displayMetricsA0X3.widthPixels;
                            int i45 = i44 - i29;
                            int i46 = i43 >= i45 ? (i43 - i45) + i01.A02 : i41 <= i28 ? (i41 - i28) - i01.A02 : 0;
                            int i47 = i41 - i46;
                            int i48 = i42 - i46;
                            if (num5 == num6) {
                                i48 = i42 + i46;
                            }
                            if (i48 < i42 || paddingLeft2 - i48 < i42 * 2 || ((i44 + i48) - i47) - paddingLeft2 < i42) {
                                num6 = C0RG.A01;
                                if (num5 != num6) {
                                    i38 -= paddingLeft2;
                                }
                                i47 = i38;
                                i48 = 0;
                            }
                            Integer num7 = C0RG.A0C;
                            layoutParams.x = (i47 - (num5 == num7 ? 0 : i01.A0I.getPaddingLeft())) + iArr5[0];
                            C37298Hmk c37298Hmk = i01.A05;
                            if (c37298Hmk != null) {
                                C24750yX.A0G(num6, 0);
                                C24750yX.A0G(num3, 1);
                                if (c37298Hmk.A0C != num6 || c37298Hmk.A0E != num3 || c37298Hmk.A0D != num5 || c37298Hmk.A01 != i48) {
                                    c37298Hmk.A0C = num6;
                                    c37298Hmk.A0E = num3;
                                    c37298Hmk.A0D = num5;
                                    c37298Hmk.A01 = i48;
                                    ViewGroup.LayoutParams layoutParams7 = c37298Hmk.A0A.getLayoutParams();
                                    if (layoutParams7 instanceof FrameLayout.LayoutParams) {
                                        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams7;
                                        int iIntValue2 = c37298Hmk.A0D.intValue();
                                        if (iIntValue2 != 2) {
                                            int i49 = iIntValue2 == 0 ? 8388611 : 8388613;
                                            layoutParams8.gravity = i49;
                                        }
                                    }
                                    if (c37298Hmk.A0C == C0RG.A01) {
                                        Integer num8 = c37298Hmk.A0E;
                                        Integer num9 = C0RG.A0N;
                                        i6 = C01892.fds_tooltip_arrow_edge_top;
                                        if (num8 == num9) {
                                            i6 = C01892.fds_tooltip_arrow_edge_bottom;
                                        }
                                    } else if (c37298Hmk.A0D == num7) {
                                        i6 = C01892.fds_tooltip_arrow_center_bottom;
                                    } else {
                                        Integer num10 = c37298Hmk.A0E;
                                        Integer num11 = C0RG.A0N;
                                        i6 = C01892.fds_tooltip_arrow_inset_top;
                                        if (num10 == num11) {
                                            i6 = C01892.fds_tooltip_arrow_inset_bottom;
                                        }
                                    }
                                    Drawable drawable2 = c37298Hmk.getContext().getDrawable(i6);
                                    c37298Hmk.A05 = drawable2;
                                    if (drawable2 != null) {
                                        drawable2.mutate();
                                    }
                                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(c37298Hmk.A02, PorterDuff.Mode.MULTIPLY);
                                    Drawable drawable3 = c37298Hmk.A05;
                                    if (drawable3 != null) {
                                        drawable3.setColorFilter(porterDuffColorFilter);
                                    }
                                    c37298Hmk.A0A.getBackground().setColorFilter(porterDuffColorFilter);
                                    c37298Hmk.invalidate();
                                }
                            }
                            int paddingLeft3 = num5 == num6 ? i48 + i01.A0I.getPaddingLeft() : (measuredWidth3 - i48) - i01.A0I.getPaddingRight();
                            Integer num12 = C0RG.A0N;
                            PopoverViewFlipper popoverViewFlipper2 = i01.A0I;
                            Point point = new Point(paddingLeft3, num3 == num12 ? AbstractC36436HSr.A0B(popoverViewFlipper2, measuredHeight4) : popoverViewFlipper2.getPaddingTop());
                            popoverViewFlipper = i01.A0I;
                            i3 = point.x;
                            measuredHeight = point.y;
                        }
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(c42019Jtv.A0I);
                    marginLayoutParamsA0i2.leftMargin = 0;
                    marginLayoutParamsA0i2.rightMargin = 0;
                    int[] iArr6 = new int[2];
                    view.getLocationInWindow(iArr6);
                    int i50 = c42019Jtv.A05;
                    int i51 = c42019Jtv.A02;
                    int i52 = iArr6[0] + c42019Jtv.A03;
                    int i53 = iArr6[1] + c42019Jtv.A04;
                    DisplayMetrics displayMetricsA08 = C18O.A08(c42019Jtv.A0F);
                    int i54 = displayMetricsA08.widthPixels;
                    int i55 = displayMetricsA08.heightPixels;
                    int i56 = i53 + i51;
                    c42019Jtv.A0J.measure(View.MeasureSpec.makeMeasureSpec(i50, 0), AbstractC36436HSr.A06(AbstractC36435HSq.A0F(i55, i53, i56)));
                    int measuredWidth4 = c42019Jtv.A0I.getMeasuredWidth();
                    measuredHeight = c42019Jtv.A0I.getMeasuredHeight();
                    int paddingLeft4 = c42019Jtv.A0I.getPaddingLeft();
                    int paddingRight2 = c42019Jtv.A0I.getPaddingRight();
                    int height4 = view.getRootView().getHeight();
                    int i57 = measuredWidth4 + paddingLeft4 + paddingRight2;
                    boolean z4 = false;
                    int i58 = -1;
                    if (i57 >= i54) {
                        z4 = true;
                        i58 = measuredWidth4;
                    }
                    ((ViewGroup.LayoutParams) layoutParams).width = i58;
                    int i59 = measuredHeight;
                    if (c42019Jtv.A0W) {
                        i59 = -1;
                    }
                    ((ViewGroup.LayoutParams) layoutParams).height = i59;
                    FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) c42019Jtv.A0I.getLayoutParams();
                    if (z) {
                        int i60 = i52 + (i50 / 2);
                        boolean zA1Z2 = AbstractC36437HSs.A1Z(measuredHeight, i53);
                        boolean z5 = c42019Jtv.A0X;
                        if (z5) {
                            zA1Z2 = AbstractC36437HSs.A1Z(measuredHeight, i56);
                        }
                        int i61 = c42019Jtv.A07;
                        int i62 = i55 - i61;
                        boolean zA1Z3 = AbstractC36437HSs.A1Z(i56 + measuredHeight, i62);
                        if (z5) {
                            zA1Z3 = AbstractC36437HSs.A1Z(i53 + measuredHeight, i62);
                        }
                        if (zA1Z2) {
                            boolean z6 = c42019Jtv.A0O != C0RG.A0C;
                            boolean z7 = zA1Z3 && (num2 = c42019Jtv.A0O) != C0RG.A0C && (num2 == C0RG.A01 || (num2 == C0RG.A00 && !zA1Z2));
                            if (i53 < c42019Jtv.A0A || i53 >= i62) {
                                z6 = false;
                                z7 = false;
                            } else if (z6 || z7) {
                                z2 = false;
                                if (!c42019Jtv.A0Z) {
                                    boolean z8 = z5 ? false : true;
                                    if (z7) {
                                        int i63 = i56 - (c42019Jtv.A0D - (z8 ? c42019Jtv.A06 : 0));
                                        ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = i63;
                                        if (!z5) {
                                            i51 = 0;
                                        }
                                        ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = i63 - i51;
                                        Rect rect = A0e;
                                        view.getWindowVisibleDisplayFrame(rect);
                                        int i64 = rect.top;
                                        if (i64 <= 0) {
                                            i64 = 0;
                                        }
                                        int i65 = ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin;
                                        int i66 = i64 + c42019Jtv.A0A;
                                        if (i65 < i66) {
                                            ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = i66;
                                        }
                                        layoutParams.windowAnimations = C01942._name_removed__res_0x7f1f02d7;
                                        layoutParams9.gravity = 49;
                                        layoutParams.gravity = 49;
                                        if (z8) {
                                            PopoverViewFlipper popoverViewFlipper3 = c42019Jtv.A0I;
                                            Integer num13 = C0RG.A0C;
                                            if (popoverViewFlipper3.A06 != num13) {
                                                popoverViewFlipper3.A06 = num13;
                                                popoverViewFlipper3.invalidate();
                                                popoverViewFlipper3.requestLayout();
                                            }
                                        }
                                        i = i60;
                                        measuredHeight = 0;
                                    } else if (z6) {
                                        int i67 = (height4 - i53) - (c42019Jtv.A0C - (z8 ? c42019Jtv.A01 : 0));
                                        ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = i67;
                                        if (!z5) {
                                            i51 = 0;
                                        }
                                        int i68 = i67 - i51;
                                        ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = i68;
                                        if (i68 < i61) {
                                            ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = i61;
                                        }
                                        layoutParams.windowAnimations = C01942._name_removed__res_0x7f1f02d6;
                                        layoutParams9.gravity = 81;
                                        layoutParams.gravity = 81;
                                        if (z8) {
                                            PopoverViewFlipper popoverViewFlipper4 = c42019Jtv.A0I;
                                            Integer num14 = C0RG.A01;
                                            if (popoverViewFlipper4.A06 != num14) {
                                                popoverViewFlipper4.A06 = num14;
                                                popoverViewFlipper4.invalidate();
                                                popoverViewFlipper4.requestLayout();
                                            }
                                        }
                                        i = i60;
                                    } else {
                                        measuredHeight /= 2;
                                        i = i54 / 2;
                                        layoutParams.windowAnimations = C01942._name_removed__res_0x7f1f02d5;
                                        layoutParams9.gravity = 17;
                                        layoutParams.gravity = 17;
                                        PopoverViewFlipper popoverViewFlipper5 = c42019Jtv.A0I;
                                        Integer num15 = C0RG.A00;
                                        if (popoverViewFlipper5.A06 != num15) {
                                            popoverViewFlipper5.A06 = num15;
                                            popoverViewFlipper5.invalidate();
                                            popoverViewFlipper5.requestLayout();
                                        }
                                    }
                                    if (z2) {
                                        i60 += paddingLeft4;
                                        i2 = (i54 - measuredWidth4) / 2;
                                        ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = i2;
                                        ((ViewGroup.MarginLayoutParams) layoutParams9).rightMargin = i2;
                                        i3 = i;
                                        c42019Jtv.A0I.setLayoutParams(layoutParams9);
                                        PopoverViewFlipper popoverViewFlipper6 = c42019Jtv.A0I;
                                        num = popoverViewFlipper6.A06;
                                        if (num != C0RG.A00) {
                                            if (num == C0RG.A01) {
                                                Drawable drawable4 = popoverViewFlipper6.A01;
                                                if (drawable4 != null) {
                                                    intrinsicWidth = drawable4.getIntrinsicWidth();
                                                    intrinsicHeight = popoverViewFlipper6.A01.getIntrinsicHeight();
                                                    i4 = i60 - (intrinsicWidth / 2);
                                                    paddingTop = popoverViewFlipper6.getMeasuredHeight() - popoverViewFlipper6.getPaddingBottom();
                                                    drawable = popoverViewFlipper6.A01;
                                                    drawable.setBounds(i4, paddingTop, intrinsicWidth + i4, intrinsicHeight + paddingTop);
                                                }
                                            } else {
                                                Drawable drawable5 = popoverViewFlipper6.A02;
                                                if (drawable5 != null) {
                                                    intrinsicWidth = drawable5.getIntrinsicWidth();
                                                    intrinsicHeight = popoverViewFlipper6.A02.getIntrinsicHeight();
                                                    i4 = i60 - (intrinsicWidth / 2);
                                                    paddingTop = popoverViewFlipper6.getPaddingTop() - intrinsicHeight;
                                                    drawable = popoverViewFlipper6.A02;
                                                    drawable.setBounds(i4, paddingTop, intrinsicWidth + i4, intrinsicHeight + paddingTop);
                                                }
                                            }
                                        }
                                    } else if (!z4) {
                                        int iA062 = c42019Jtv.A06();
                                        if ((!c42019Jtv.A0U || iA062 <= 0 || iA062 >= C18O.A08(c42019Jtv.A0F).widthPixels) && c42019Jtv.A0U) {
                                            int i69 = layoutParams.gravity;
                                            if (i57 == i54) {
                                                i5 = 5;
                                                if (c42019Jtv.A0H.getDefaultDisplay().getRotation() == 1) {
                                                    i5 = 3;
                                                }
                                            } else {
                                                i5 = 1;
                                            }
                                            layoutParams.gravity = i69 | i5;
                                            layoutParams9.gravity |= 1;
                                            if (!z4) {
                                            }
                                            i60 += paddingLeft4;
                                            i2 = (i54 - measuredWidth4) / 2;
                                            ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = i2;
                                            ((ViewGroup.MarginLayoutParams) layoutParams9).rightMargin = i2;
                                            i3 = i;
                                            c42019Jtv.A0I.setLayoutParams(layoutParams9);
                                            PopoverViewFlipper popoverViewFlipper62 = c42019Jtv.A0I;
                                            num = popoverViewFlipper62.A06;
                                            if (num != C0RG.A00) {
                                            }
                                        } else {
                                            layoutParams.gravity |= 3;
                                            layoutParams9.gravity |= 3;
                                        }
                                        if (c42019Jtv.A0a) {
                                            int i70 = i52 + i50;
                                            int i71 = c42019Jtv.A08;
                                            if (i52 < i71) {
                                                i52 = i71;
                                            }
                                            int i72 = c42019Jtv.A09;
                                            if (i52 + measuredWidth4 + i72 > i54) {
                                                int i73 = i54 - i70;
                                                if (i73 >= i72) {
                                                    i72 = i73;
                                                }
                                                if (i72 + measuredWidth4 + i71 > i54) {
                                                    i52 = (i54 - measuredWidth4) / 2;
                                                    i = i52 + (measuredWidth4 / 2);
                                                } else {
                                                    i52 = (i54 - measuredWidth4) - i72;
                                                    i = i54 - i72;
                                                }
                                            } else {
                                                i = i52;
                                            }
                                            ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = i52;
                                            i2 = 0;
                                        } else {
                                            int i74 = measuredWidth4 / 2;
                                            int i75 = i60 - i74;
                                            int iA063 = c42019Jtv.A06();
                                            if ((!c42019Jtv.A0U || iA063 <= 0 || iA063 >= C18O.A08(c42019Jtv.A0F).widthPixels) && c42019Jtv.A0U) {
                                                i = i74 + i75;
                                                if (i75 < (-paddingLeft4)) {
                                                    i75 = 0;
                                                    i = 0;
                                                }
                                                paddingLeft4 = i75;
                                                if (i75 + measuredWidth4 > i54 + paddingRight2) {
                                                    paddingLeft4 = (i54 - measuredWidth4) + paddingRight2;
                                                    i = paddingLeft4 + measuredWidth4;
                                                }
                                                i2 = (i54 - measuredWidth4) - paddingLeft4;
                                                i60 -= paddingLeft4;
                                                ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = paddingLeft4;
                                            } else {
                                                if (c42019Jtv.A0B > 0) {
                                                    if (i75 >= paddingLeft4) {
                                                        paddingLeft4 = i75;
                                                        if (i75 + measuredWidth4 > i54 + paddingRight2) {
                                                            paddingLeft4 = (i54 - measuredWidth4) + paddingRight2;
                                                        }
                                                    }
                                                    i = i74 + paddingLeft4;
                                                }
                                                i2 = (i54 - measuredWidth4) - paddingLeft4;
                                                i60 -= paddingLeft4;
                                                ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = paddingLeft4;
                                            }
                                        }
                                        ((ViewGroup.MarginLayoutParams) layoutParams9).rightMargin = i2;
                                        i3 = i;
                                        c42019Jtv.A0I.setLayoutParams(layoutParams9);
                                        PopoverViewFlipper popoverViewFlipper622 = c42019Jtv.A0I;
                                        num = popoverViewFlipper622.A06;
                                        if (num != C0RG.A00) {
                                        }
                                    }
                                }
                            }
                            z2 = true;
                            if (!c42019Jtv.A0Z) {
                            }
                        }
                    } else {
                        layoutParams.windowAnimations = C01942._name_removed__res_0x7f1f02d5;
                        layoutParams9.gravity = 17;
                        layoutParams.gravity = 17;
                        i3 = i54 / 2;
                        measuredHeight /= 2;
                        PopoverViewFlipper popoverViewFlipper7 = c42019Jtv.A0I;
                        Integer num16 = C0RG.A00;
                        if (popoverViewFlipper7.A06 != num16) {
                            popoverViewFlipper7.A06 = num16;
                            popoverViewFlipper7.invalidate();
                            popoverViewFlipper7.requestLayout();
                        }
                    }
                    popoverViewFlipper = c42019Jtv.A0I;
                    if (popoverViewFlipper.A03 != null) {
                        layoutParams.windowAnimations = 0;
                    }
                }
                popoverViewFlipper.setPivotX(i3);
                popoverViewFlipper.setPivotY(measuredHeight);
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive() && !c42019Jtv.A0V) {
                ViewTreeObserver.OnPreDrawListener k13 = c42019Jtv.A0G;
                if (k13 == null) {
                    k13 = new K13(c42019Jtv, 0);
                    c42019Jtv.A0G = k13;
                }
                viewTreeObserver.addOnPreDrawListener(k13);
                c42019Jtv.A0V = true;
            }
            if (c42019Jtv.A0Y) {
                if (!c42019Jtv.A0J.isAttachedToWindow() || A05()) {
                    return;
                }
                if (layoutParams.token != null) {
                    c42019Jtv.A0H.updateViewLayout(c42019Jtv.A0J, layoutParams);
                    return;
                }
                A03(viewTreeObserver, c42019Jtv);
                if (c42019Jtv.A0Y) {
                    c42019Jtv.A07();
                    return;
                }
                return;
            }
            if (A05()) {
                ViewGroup viewGroup = (ViewGroup) view.getRootView();
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(((ViewGroup.LayoutParams) layoutParams).width, ((ViewGroup.LayoutParams) layoutParams).height, layoutParams.gravity);
                    ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin = layoutParams.y;
                    ((ViewGroup.MarginLayoutParams) layoutParams10).leftMargin = layoutParams.x;
                    viewGroup.addView(c42019Jtv.A0J, layoutParams10);
                } else {
                    viewGroup.addView(c42019Jtv.A0J, layoutParams);
                }
            } else {
                if (layoutParams.token == null) {
                    A03(viewTreeObserver, c42019Jtv);
                    return;
                }
                c42019Jtv.A0H.addView(c42019Jtv.A0J, layoutParams);
            }
            c42019Jtv.A0Y = true;
            C27534Cwq c27534Cwq = c42019Jtv.A0M;
            if (c27534Cwq != null) {
                c27534Cwq.A00();
            }
        } catch (WindowManager.BadTokenException e) {
            C18960nH.A0A(C42019Jtv.class, "PopoverWindow failed. View: %s [%s]. isAnchor: %b", e, view2, view2 != null ? Integer.valueOf(view2.getId()) : "", Boolean.valueOf(z));
        }
    }

    private void A02(View view, FbUserSession fbUserSession, boolean z) {
        if (A05()) {
            A01(view, fbUserSession, this, z);
        } else {
            view.post(this.A0c);
        }
    }

    public static void A03(ViewTreeObserver viewTreeObserver, C42019Jtv c42019Jtv) {
        if (viewTreeObserver != null && viewTreeObserver.isAlive() && c42019Jtv.A0V) {
            ViewTreeObserver.OnPreDrawListener k13 = c42019Jtv.A0G;
            if (k13 == null) {
                k13 = new K13(c42019Jtv, 0);
                c42019Jtv.A0G = k13;
            }
            viewTreeObserver.removeOnPreDrawListener(k13);
            c42019Jtv.A0V = false;
        }
    }

    public static void A04(C42019Jtv c42019Jtv) {
        c42019Jtv.A0J = new C37303Hms(c42019Jtv.A0F, c42019Jtv);
        LayoutInflater.from(c42019Jtv.A0F).inflate(C01932._name_removed__res_0x7f1e0213, c42019Jtv.A0J);
        PopoverViewFlipper popoverViewFlipper = (PopoverViewFlipper) c42019Jtv.A0J.requireViewById(R.id._name_removed__res_0x7f0b083c);
        c42019Jtv.A0I = popoverViewFlipper;
        c42019Jtv.A0D = popoverViewFlipper.getPaddingTop();
        c42019Jtv.A0C = c42019Jtv.A0I.getPaddingBottom();
        PopoverViewFlipper popoverViewFlipper2 = c42019Jtv.A0I;
        popoverViewFlipper2.A04.Crc(new C39045IfH(c42019Jtv, 0));
        int iA06 = c42019Jtv.A06();
        c42019Jtv.A0B = iA06;
        c42019Jtv.A0U = AnonymousClass001.A1O(iA06);
        TypedArray typedArrayObtainStyledAttributes = c42019Jtv.A0F.obtainStyledAttributes((AttributeSet) null, AbstractC43441vY.A1w);
        c42019Jtv.A0U = typedArrayObtainStyledAttributes.getBoolean(2, c42019Jtv.A0U);
        c42019Jtv.A0X = typedArrayObtainStyledAttributes.getBoolean(7, c42019Jtv.A0X);
        c42019Jtv.A0R = typedArrayObtainStyledAttributes.getBoolean(1, c42019Jtv.A0R);
        c42019Jtv.A0a = typedArrayObtainStyledAttributes.getBoolean(0, c42019Jtv.A0a);
        c42019Jtv.A0D = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, c42019Jtv.A0D);
        c42019Jtv.A0C = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, c42019Jtv.A0C);
        c42019Jtv.A08 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, c42019Jtv.A08);
        c42019Jtv.A0A = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, c42019Jtv.A0A);
        c42019Jtv.A09 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, c42019Jtv.A09);
        c42019Jtv.A07 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, c42019Jtv.A07);
        typedArrayObtainStyledAttributes.recycle();
        if (c42019Jtv instanceof I01) {
            PopoverViewFlipper popoverViewFlipper3 = c42019Jtv.A0I;
            C42379K5h c42379K5h = new C42379K5h();
            AbstractC36438HSt.A19(popoverViewFlipper3);
            popoverViewFlipper3.A04 = c42379K5h;
            PopoverViewFlipper popoverViewFlipper4 = c42019Jtv.A0I;
            popoverViewFlipper4.A03 = new C42377K5f();
            popoverViewFlipper4.setPadding(popoverViewFlipper4.getPaddingLeft(), c42019Jtv.A0F.getResources().getDimensionPixelOffset(2132344832), c42019Jtv.A0I.getPaddingRight(), c42019Jtv.A0I.getPaddingBottom());
        }
    }

    public static boolean A05() {
        return Boolean.getBoolean("popover_attach_to_activity") || EndToEnd.isRunningEndToEndTest();
    }

    private int A06() {
        boolean z = this instanceof I01;
        Context context = this.A0F;
        return z ? context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900cd) + this.A0I.getPaddingLeft() + this.A0I.getPaddingRight() : AbstractC36435HSq.A0J(context.getResources(), R.dimen._name_removed__res_0x7f070030);
    }

    public void A07() {
        if (this.A0Y) {
            PopoverViewFlipper popoverViewFlipper = this.A0I;
            JV8 jv8 = this.A0d;
            if (popoverViewFlipper.A03 == null) {
                jv8.A00();
                return;
            }
            if (popoverViewFlipper.A04.BVF()) {
                popoverViewFlipper.A04.ARH();
            }
            InterfaceC44427KwV interfaceC44427KwV = popoverViewFlipper.A03;
            if (interfaceC44427KwV == null || interfaceC44427KwV.BVF()) {
                return;
            }
            popoverViewFlipper.A03.C10(popoverViewFlipper, jv8);
        }
    }

    public void A08() {
        View viewA0h;
        WeakReference weakReference = this.A0P;
        if (weakReference == null || (viewA0h = AbstractC36435HSq.A0h(weakReference)) == null) {
            return;
        }
        A02(viewA0h, AbstractC22358AkJ.A0N(this.A0F), true);
    }

    public void A09() {
        WeakReference weakReference;
        View viewA0h;
        if (!this.A0Y || (weakReference = this.A0P) == null || (viewA0h = AbstractC36435HSq.A0h(weakReference)) == null) {
            return;
        }
        A02(viewA0h, AbstractC22358AkJ.A0N(this.A0F), this.A0S);
    }

    public void A0A(View view) {
        int width;
        int height;
        if (view == null) {
            width = 0;
            height = 0;
        } else {
            width = view.getWidth();
            height = view.getHeight();
        }
        A0E(view, 0, 0, width, height);
    }

    public void A0B(View view) {
        PopoverViewFlipper popoverViewFlipper = this.A0I;
        if (view != null) {
            popoverViewFlipper.removeAllViews();
            popoverViewFlipper.addView(view, AbstractC36438HSt.A0T());
        }
    }

    public void A0C(View view) {
        if (this instanceof I04) {
            C24750yX.A0G(view, 0);
        } else if (!this.A0R) {
            this.A0P = view != null ? AbstractC93734aB.A1C(view) : null;
            this.A0S = false;
            A02(view, AbstractC22358AkJ.A0N(this.A0F), false);
            return;
        }
        A0A(view);
        A08();
    }

    public void A0D(View view, int i, int i2) {
        int width;
        int height;
        if (view == null) {
            width = 0;
            height = 0;
        } else {
            width = view.getWidth();
            height = view.getHeight();
        }
        A0E(view, i, i2, width, height);
    }

    public void A0E(View view, int i, int i2, int i3, int i4) {
        this.A0P = view != null ? AbstractC93734aB.A1C(view) : null;
        this.A0S = true;
        this.A03 = i;
        this.A04 = i2;
        this.A05 = i3;
        this.A02 = i4;
    }

    public void A0F(CharSequence charSequence) {
        this.A0N = charSequence;
        if (this.A0Y) {
            A09();
        }
    }

    public void A0G(Integer num) {
        if (this.A0O != num) {
            this.A0O = num;
        }
    }

    public void A0H(boolean z) {
        this.A0T = z;
        if (this.A0Y) {
            A09();
        }
    }

    public void A0I(boolean z) {
        this.A0W = z;
        if (this.A0Y) {
            A09();
        }
    }

    public Context getContext() {
        return this.A0F;
    }
}
