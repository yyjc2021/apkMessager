package p000X;

import android.util.SparseArray;
import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.modelutil.BaseModel;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.factory.GraphQLServiceFactory;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public abstract class TWK {
    public final TreeJNI mFromTree;
    public final int mTypeTag;
    public SparseArray A01 = new SparseArray(8);
    public SparseArray A00 = new SparseArray(8);
    public boolean A02 = false;

    public TWK(TreeJNI treeJNI, int i) {
        this.mTypeTag = i;
        this.mFromTree = treeJNI;
    }

    public static SCO A0k(TreeJNI treeJNI, TreeJNI treeJNI2, int i) {
        SCO sco = new SCO(treeJNI, i);
        sco.A1u(treeJNI2.getTypeName());
        return sco;
    }

    public static SCQ A0l(TreeJNI treeJNI, TreeJNI treeJNI2, int i) {
        SCQ scq = new SCQ(treeJNI, i);
        scq.A1u(treeJNI2.getTypeName());
        return scq;
    }

    public static SCP A0m(TreeJNI treeJNI, TreeJNI treeJNI2, int i) {
        SCP scp = new SCP(treeJNI, i);
        scp.A1u(treeJNI2.getTypeName());
        return scp;
    }

    public static final UB1 A0n(TWK twk, GraphQLServiceFactory graphQLServiceFactory, String str) {
        TreeJNI treeJNI = twk.mFromTree;
        if (treeJNI != null) {
            return graphQLServiceFactory.newTreeBuilder(str, TreeBuilderJNI.class, 0, treeJNI);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = twk.A00;
            if (i >= sparseArray.size()) {
                twk.A00 = twk.A01;
                return graphQLServiceFactory.newTreeBuilder(str);
            }
            int iKeyAt = sparseArray.keyAt(i);
            twk.A01.put(iKeyAt, twk.A00.get(iKeyAt));
            i++;
        }
    }

    public static String A0o(TWK twk) {
        String str = (String) twk.A00.get(-2073950043);
        return str == null ? (String) twk.A01.get(-2073950043) : str;
    }

    public static void A0p(TWK twk, BaseModelWithTree baseModelWithTree) {
        twk.A1W(3355, baseModelWithTree.A0T(3355));
    }

    public static void A0q(TWK twk, BaseModelWithTree baseModelWithTree) {
        twk.A1W(3373707, baseModelWithTree.A0T(3373707));
    }

    public static void A0r(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        ImmutableList intList;
        Object objA03 = BaseModelWithTree.A03(baseModelWithTree, ImmutableList.m410of(), i);
        if (objA03 == BaseModel.A00) {
            intList = ImmutableList.m410of();
        } else if (objA03 != null) {
            intList = (ImmutableList) objA03;
        } else {
            intList = baseModelWithTree.isValid() ? baseModelWithTree.getIntList(i) : ImmutableList.m410of();
            baseModelWithTree.A0U(i, intList);
        }
        twk.A00.put(i, intList);
    }

    public static void A0s(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A00.put(i, baseModelWithTree.A0T(i));
    }

    public static void A0t(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1Z(baseModelWithTree.A0J(i), i);
        twk.A1U();
    }

    public static void A0u(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1V(i, baseModelWithTree.A0F(i));
        twk.A1U();
    }

    public static void A0v(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1Y(i, baseModelWithTree.A0V(i));
    }

    public static void A0w(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1Z(baseModelWithTree.A0L(i), i);
    }

    public static void A0x(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1W(i, baseModelWithTree.A0T(i));
        twk.A1U();
    }

    public static void A0y(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1X(i, baseModelWithTree.A0T(i));
    }

    public static void A0z(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1Z(baseModelWithTree.A0K(i), i);
    }

    public static void A10(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1W(i, baseModelWithTree.A0T(i));
        twk.A1X(116079, baseModelWithTree.A0T(116079));
    }

    public static void A11(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1W(i, baseModelWithTree.A0T(i));
    }

    public static void A12(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A00.put(i, Double.valueOf(baseModelWithTree.A0E(i)));
    }

    public static void A13(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A00.put(i, Long.valueOf(baseModelWithTree.A0G(i)));
    }

    public static void A14(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1V(i, baseModelWithTree.A0F(i));
    }

    public static void A15(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1Y(i, baseModelWithTree.A0V(i));
        twk.A1U();
    }

    public static void A16(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        ImmutableList stringList;
        Object objA03 = BaseModelWithTree.A03(baseModelWithTree, ImmutableList.m410of(), i);
        if (objA03 == BaseModel.A00) {
            stringList = ImmutableList.m410of();
        } else if (objA03 != null) {
            stringList = (ImmutableList) objA03;
        } else {
            stringList = baseModelWithTree.isValid() ? baseModelWithTree.getStringList(i) : ImmutableList.m410of();
            baseModelWithTree.A0U(i, stringList);
        }
        twk.A00.put(i, stringList);
    }

    public static void A17(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1Z(baseModelWithTree.A0J(i), i);
    }

    public static void A18(TWK twk, BaseModelWithTree baseModelWithTree, int i) {
        twk.A1X(i, baseModelWithTree.A0T(i));
        twk.A1U();
    }

    public static void A19(TWK twk, BaseModelWithTree baseModelWithTree, Class cls, int i, int i2) {
        twk.A1s(baseModelWithTree.A0N(i, cls, i2), i);
        twk.A1U();
    }

    public static void A1A(TWK twk, BaseModelWithTree baseModelWithTree, Class cls, int i, int i2) {
        twk.A1Z(baseModelWithTree.A0M(cls, i, i2), i);
    }

    public static void A1B(TWK twk, BaseModelWithTree baseModelWithTree, Class cls, int i, int i2) {
        twk.A1Z(baseModelWithTree.A0M(cls, i, i2), i);
        twk.A1U();
    }

    public static void A1C(TWK twk, BaseModelWithTree baseModelWithTree, Class cls, int i, int i2) {
        twk.A1s(baseModelWithTree.A0N(i, cls, i2), i);
    }

    public static void A1D(TWK twk, BaseModelWithTree baseModelWithTree, Enum r2, int i) {
        twk.A00.put(i, baseModelWithTree.A0O(r2, i));
    }

    public static void A1E(TWK twk, C56521SCc c56521SCc, int i) {
        twk.A1Z((GraphQLStory) c56521SCc.A0M(GraphQLStory.class, i, -541423194), i);
    }

    public static void A1F(TWK twk, C56522SCd c56522SCd, int i) {
        twk.A1Z((SCV) c56522SCd.A0L(i), i);
    }

    public static void A1G(TWK twk, C56522SCd c56522SCd, int i) {
        twk.A1Z((GraphQLPage) c56522SCd.A0M(GraphQLPage.class, i, 423427227), i);
    }

    public static void A1H(TWK twk, UB1 ub1) {
        twk.A1a(ub1);
    }

    public static void A1I(TWK twk, UB1 ub1) {
        twk.A1b(ub1);
    }

    public static void A1J(TWK twk, UB1 ub1) {
        twk.A1b(ub1);
        twk.A1o(ub1, "image", 100313435);
    }

    public static void A1K(TWK twk, UB1 ub1) {
        twk.A1c(ub1);
    }

    public static void A1L(TWK twk, UB1 ub1) {
        twk.A1j(ub1, "count", 94851343);
    }

    public static void A1M(TWK twk, UB1 ub1) {
        twk.A1j(ub1, AbstractC93724aA.A00(140), 624279747);
        twk.A1e(ub1, "csr_is_ctr_eligible", -1864310035);
        twk.A1e(ub1, "csr_is_cvr_eligible", -1163245457);
        twk.A1l(ub1, "csr_ranking_features", 201886403);
        twk.A1j(ub1, "csr_server_timestamp", -1109901385);
    }

    public static void A1N(TWK twk, UB1 ub1) {
        twk.A1o(ub1, "feedback", -191501435);
    }

    public static void A1O(TWK twk, UB1 ub1) {
        twk.A1o(ub1, "page", 3433103);
    }

    public static void A1P(TWK twk, UB1 ub1, String str, int i) {
        twk.A1e(ub1, str, i);
        twk.A1e(ub1, "is_vt_odir_eligible", 1803997676);
        twk.A1l(ub1, "l2_l3_index", -1859323213);
        twk.A1l(ub1, "l2_sim_tags", -1472245414);
        twk.A1l(ub1, "lift_opportunity_int_dict", -744693082);
        twk.A1l(ub1, "lift_opportunity_string_dict", 472672900);
    }

    public static void A1Q(TWK twk, UB1 ub1, String str, int i) {
        twk.A1i(ub1, str, i);
        twk.A1j(ub1, "sponsored_server_age_in_sec", -930508179);
        twk.A1i(ub1, "sponsored_server_clk", -1156707092);
        twk.A1i(ub1, "sponsored_server_conv", -1498178390);
        twk.A1i(ub1, "sponsored_server_final_clk", 387240739);
    }

    public static void A1R(TWK twk, UB1 ub1, String str, int i) {
        twk.A1o(ub1, str, i);
        twk.A1o(ub1, "profile_picture", 1782764648);
    }

    private final void A1a(UB1 ub1) {
        A1l(ub1, "name", 3373707);
    }

    private final void A1b(UB1 ub1) {
        A1l(ub1, "id", 3355);
    }

    private final void A1c(UB1 ub1) {
        A1q(ub1, "url", 116079);
    }

    public final Tree A1S(String str, Class cls, int i) {
        UB1 ub1A0n = A0n(this, C58482jf.A00(), str);
        A1d(ub1A0n);
        return ub1A0n.getResult(cls, i);
    }

    public final Tree A1T(String str, Class cls, int i) {
        UB1 ub1A0n = A0n(this, C58482jf.A00(), str);
        this.A02 = true;
        A1d(ub1A0n);
        this.A02 = false;
        return ub1A0n.getResult(cls, i);
    }

    public void A1U() {
        this.A01 = this.A00.clone();
        this.A00.clear();
    }

    public final void A1V(int i, int i2) {
        this.A00.put(i, Integer.valueOf(i2));
    }

    public final void A1W(int i, String str) {
        this.A00.put(i, str);
    }

    public final void A1X(int i, String str) {
        this.A00.put(i, str);
    }

    public final void A1Y(int i, boolean z) {
        this.A00.put(i, Boolean.valueOf(z));
    }

    public final void A1Z(InterfaceC39441nf interfaceC39441nf, int i) {
        this.A00.put(i, interfaceC39441nf);
    }

    public abstract void A1d(UB1 ub1);

    public final void A1e(UB1 ub1, String str, int i) {
        Object obj = this.A00.get(i, null);
        if (obj != null) {
            ((TreeBuilderJNI) ub1).setBoolean(str, (Boolean) obj);
        }
    }

    public final void A1f(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ((TreeBuilderJNI) ub1).setString(str, (String) obj2);
        }
    }

    public final void A1g(UB1 ub1, String str, int i) {
        Object obj = this.A00.get(i, null);
        if (obj != null) {
            ((TreeBuilderJNI) ub1).setString(str, ((Enum) obj).name());
        }
    }

    public final void A1h(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            if (obj2 != null) {
                C4GG it = ((ImmutableCollection) obj2).iterator();
                while (it.hasNext()) {
                    builder.add((Object) ((Enum) it.next()).name());
                }
            }
            ub1.setStringList(str, builder.build());
        }
    }

    public final void A1i(UB1 ub1, String str, int i) {
        Object obj = this.A00.get(i, null);
        if (obj != null) {
            ub1.setDouble(str, (Double) obj);
        }
    }

    public final void A1j(UB1 ub1, String str, int i) {
        Object obj = this.A00.get(i, null);
        if (obj != null) {
            ((TreeBuilderJNI) ub1).setInt(str, (Integer) obj);
        }
    }

    public final void A1k(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ub1.setIntList(str, (ImmutableCollection) obj2);
        }
    }

    public final void A1l(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ((TreeBuilderJNI) ub1).setString(str, (String) obj2);
        }
    }

    public final void A1m(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ub1.setStringList(str, (ImmutableCollection) obj2);
        }
    }

    public final void A1n(UB1 ub1, String str, int i) {
        Object obj = this.A00.get(i, null);
        if (obj != null) {
            ub1.setTime(str, (Long) obj);
        }
    }

    public final void A1o(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object objA0H = this.A00.get(i, obj);
        if (objA0H != obj) {
            if (objA0H != null && !((Tree) objA0H).isValidGraphServicesJNIModel()) {
                BaseModelWithTree baseModelWithTree = (BaseModelWithTree) objA0H;
                objA0H = this.A02 ? baseModelWithTree.A0H() : baseModelWithTree.A0I();
            }
            Tree tree = (Tree) objA0H;
            if (this.A02) {
                ub1.setTreeFaster_UNSAFE(str, tree);
            } else {
                ub1.setTree(str, tree);
            }
        }
    }

    public final void A1p(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            if (obj2 != null) {
                C4GG it = ((ImmutableCollection) obj2).iterator();
                while (it.hasNext()) {
                    Tree treeA0H = (Tree) it.next();
                    if (!treeA0H.isValidGraphServicesJNIModel()) {
                        BaseModelWithTree baseModelWithTree = (BaseModelWithTree) treeA0H;
                        treeA0H = this.A02 ? baseModelWithTree.A0H() : baseModelWithTree.A0I();
                    }
                    builder.add((Object) treeA0H);
                }
            }
            boolean z = this.A02;
            ImmutableList immutableListBuild = builder.build();
            if (z) {
                ub1.setTreeListFaster_UNSAFE(str, immutableListBuild);
            } else {
                ub1.setTreeList(str, immutableListBuild);
            }
        }
    }

    public final void A1q(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ((TreeBuilderJNI) ub1).setString(str, (String) obj2);
        }
    }

    public final void A1r(UB1 ub1, String str, int i) {
        Object obj = BaseModel.A00;
        Object obj2 = this.A00.get(i, obj);
        if (obj2 != obj) {
            ub1.setStringList(str, (ImmutableCollection) obj2);
        }
    }

    public final void A1s(ImmutableList immutableList, int i) {
        this.A00.put(i, immutableList);
    }

    public final void A1t(Enum r2, int i) {
        this.A00.put(i, r2);
    }

    public final void A1u(String str) {
        A1W(-2073950043, str);
    }
}
