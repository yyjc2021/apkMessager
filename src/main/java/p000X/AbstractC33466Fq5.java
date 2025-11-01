package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Fq5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33466Fq5 {
    public static final Lf3 A00(String str, String str2, String str3) {
        C18P.A1I(str, str2);
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("TextWithEntities", C64Z.class, 1342072150);
        treeBuilderJNI.setString("text", str);
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA08 = AbstractC18130li.A08(str, str2, 0, false);
        if (iA08 >= 0 && iA08 < str.length()) {
            TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Page", C64Z.class, 2012351341);
            treeBuilderJNI2.setString("id", AbstractC10760Rg.A0Z(str2, "_ID"));
            treeBuilderJNI2.setString("name", str2);
            treeBuilderJNI2.setString("url", str3);
            Tree result = treeBuilderJNI2.getResult(C58462jc.class, 2012351341);
            C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder(AbstractC56223RyW.A00(5), C64Z.class, -378253412);
            c64z.setTree("entity", result);
            c64z.A07("offset", iA08);
            c64z.A07("length", str2.length());
            ImmutableList immutableListA14 = ECF.A14(builder, c64z.getResult(C58462jc.class, -378253412));
            if (immutableListA14 != null) {
                treeBuilderJNI.setTreeList("ranges", (Iterable) immutableListA14);
            }
        }
        Lf3 lf3 = (Lf3) treeBuilderJNI.getResult(Lf3.class, 1342072150);
        C24750yX.A0C(lf3);
        return lf3;
    }
}
