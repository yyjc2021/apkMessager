package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2jc */
/* loaded from: classes2.dex */
public final class C58462jc extends HT4 {
    public C58462jc(int i, int[] iArr) {
        super(i, iArr);
    }

    @NeverInline
    public static C64Z A00() {
        return (C64Z) C58482jf.A00().newTreeBuilder("StoryOverlayRectangle", C64Z.class, 1291861580);
    }

    public static C64Z A01() {
        return (C64Z) C58482jf.A00().newTreeBuilder("User", C64Z.class, 684260477);
    }

    @NeverInline
    public static C64Z A02() {
        return (C64Z) C58482jf.A00().newTreeBuilder("Image", C64Z.class, -182933280);
    }

    public static C58462jc A03(C58462jc c58462jc) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (c58462jc == null) {
            return null;
        }
        if (c58462jc.isValidGraphServicesJNIModel()) {
            result = c58462jc.reinterpret(C58462jc.class, -1575321092);
        } else {
            if (!(c58462jc instanceof Tree) || !c58462jc.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MessengerInboxUnit", C64Z.class, -1575321092, c58462jc)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(C58462jc.class, -1575321092);
        }
        return (C58462jc) result;
    }

    public static C58462jc A04(C58462jc c58462jc) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (c58462jc == null) {
            return null;
        }
        if (c58462jc.isValidGraphServicesJNIModel()) {
            result = c58462jc.reinterpret(C58462jc.class, 1129561912);
        } else {
            if (!(c58462jc instanceof Tree) || !c58462jc.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(ECE.A00(119), C64Z.class, 1129561912, c58462jc)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(C58462jc.class, 1129561912);
        }
        return (C58462jc) result;
    }

    public static C58462jc A05(C58462jc c58462jc) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (c58462jc == null) {
            return null;
        }
        if (c58462jc.isValidGraphServicesJNIModel()) {
            result = c58462jc.reinterpret(C58462jc.class, 684260477);
        } else {
            String typeName = c58462jc.getTypeName();
            if (typeName == null || !(c58462jc instanceof Tree) || !c58462jc.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, 684260477, c58462jc)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(C58462jc.class, 684260477);
        }
        return (C58462jc) result;
    }

    public static C58462jc A06(C58462jc c58462jc) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (c58462jc == null) {
            return null;
        }
        if (c58462jc.isValidGraphServicesJNIModel()) {
            result = c58462jc.reinterpret(C58462jc.class, -1321551970);
        } else {
            if (!(c58462jc instanceof Tree) || !c58462jc.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("PaymentsSection", C64Z.class, -1321551970, c58462jc)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(C58462jc.class, -1321551970);
        }
        return (C58462jc) result;
    }

    public static boolean A07(int i, Object obj) {
        return (obj instanceof C58462jc) && ((TreeJNI) obj).mTypeTag == i;
    }

    public C7H8 A0w() {
        return (C7H8) A0K(-1754080002, C7H8.class, 1748364432);
    }

    public C9ED A0x() {
        return (C9ED) A0K(535888496, C9ED.class, 599211397);
    }

    public /* bridge */ /* synthetic */ C58462jc A0y() {
        return C18N.A0K(this, 1934729419, -1425716356);
    }

    public /* bridge */ /* synthetic */ C58462jc A0z() {
        return (C58462jc) A0L(266399994, C58462jc.class, -940010585);
    }

    public /* bridge */ /* synthetic */ C58462jc A10() {
        return C18N.A0K(this, 266399994, 1580291452);
    }

    public /* bridge */ /* synthetic */ C58462jc A11() {
        return (C58462jc) A0T(C58462jc.class, 196745266);
    }

    public /* bridge */ /* synthetic */ C58462jc A12() {
        return (C58462jc) A0U(C58462jc.class, -934296781);
    }

    public /* bridge */ /* synthetic */ C58462jc A13() {
        return C18N.A0K(this, 696777252, 1655859142);
    }

    public /* bridge */ /* synthetic */ C58462jc A14() {
        return C18N.A0K(this, -1890252483, 1660608901);
    }

    public /* bridge */ /* synthetic */ C58462jc A15() {
        return C18N.A0K(this, -891050150, 16480762);
    }

    public /* bridge */ /* synthetic */ C58462jc A16() {
        return (C58462jc) A0L(-816631278, C58462jc.class, -137131909);
    }

    public /* bridge */ /* synthetic */ C31686Eqn A17() {
        return (C31686Eqn) A0L(-616808, C31686Eqn.class, -494128793);
    }

    @NeverInline
    public /* bridge */ /* synthetic */ C31686Eqn A18() {
        return (C31686Eqn) A0L(266399994, C31686Eqn.class, -494128793);
    }

    public /* bridge */ /* synthetic */ EL3 A19() {
        return (EL3) A0L(266399994, EL3.class, 1911470645);
    }

    public /* bridge */ /* synthetic */ C38020I4n A1A() {
        return (C38020I4n) A0L(591189366, C38020I4n.class, -895192639);
    }

    public /* bridge */ /* synthetic */ C6GM A1B() {
        return (C6GM) A0L(244603111, C6GM.class, 1042585914);
    }

    public /* bridge */ /* synthetic */ C45914LmM A1C() {
        return (C45914LmM) A0L(3242771, C45914LmM.class, -1445189448);
    }

    public I82 A1D() {
        return (I82) A0K(677603884, I82.class, 1043817606);
    }

    public ImmutableList A1E() {
        return A0c(-1161803523, I8B.class, 4978377);
    }

    public ImmutableList A1F() {
        return A0c(1824377875, C58462jc.class, -1640006950);
    }

    public ImmutableList A1G() {
        return A0c(627814927, C121885oW.class, 423528630);
    }

    public ImmutableList A1H() {
        return A0c(104993457, I8I.class, 1203327745);
    }

    public ImmutableList A1I() {
        return A0c(104993457, C58462jc.class, -1036791554);
    }

    public final ImmutableList A1J(int i) {
        return A1K(104993457, i);
    }

    @NeverInline
    public ImmutableList A1K(int i, int i2) {
        return A0c(i, C58462jc.class, i2);
    }

    public String A1L() {
        return A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(254), 576861023);
    }

    public String A1M() {
        return A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentStepType", 1345036493);
    }
}
