package com.facebook.graphql.modelutil;

import android.util.SparseArray;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.graphql.model.GraphQLFeedback;
import com.facebook.graphql.model.GraphQLObjectWithAsset3D;
import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.model.GraphQLPageRecommendationsTag;
import com.facebook.graphql.model.GraphQLPaginatedPeopleYouMayKnowFeedUnit;
import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.model.GraphQLStoryAttachment;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC121845oS;
import p000X.AbstractC47155MdJ;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC56225RyY;
import p000X.AbstractC58474THx;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C56522SCd;
import p000X.C59558TsN;
import p000X.HTY;
import p000X.SCM;
import p000X.SCP;
import p000X.SCQ;
import p000X.SCR;
import p000X.SCV;
import p000X.TWK;

/* loaded from: classes11.dex */
public abstract class BaseModelWithTree extends BaseModel {
    public Object A00;
    public final SparseArray A01;

    public BaseModelWithTree(int i, int[] iArr) {
        super(i, iArr);
        this.A01 = iArr == null ? new SparseArray(8) : null;
    }

    public static Object A03(BaseModelWithTree baseModelWithTree, Object obj, int i) {
        Object obj2;
        if (i == 571038893) {
            Object obj3 = baseModelWithTree.A00;
            if (obj3 instanceof Long) {
                return obj3;
            }
        }
        Object[] objArr = ((HTY) baseModelWithTree).A00;
        if (objArr != null) {
            int iA0D = baseModelWithTree.A0D(i);
            return iA0D >= 0 ? objArr[iA0D] : obj;
        }
        SparseArray sparseArray = baseModelWithTree.A01;
        Preconditions.checkNotNull(sparseArray);
        synchronized (sparseArray) {
            obj2 = sparseArray.get(i);
        }
        return obj2;
    }

    public final double A0E(int i) {
        Object objA03 = A03(this, Double.valueOf(0.0d), i);
        if (objA03 != null) {
            Preconditions.checkState(AbstractC93744aC.A1X(objA03, BaseModel.A00));
            return AbstractC50863Ofy.A01(objA03);
        }
        double doubleValue = isValid() ? getDoubleValue(i) : 0.0d;
        A0U(i, Double.valueOf(doubleValue));
        return doubleValue;
    }

    public final int A0F(int i) {
        Object objA03 = A03(this, 0, i);
        if (objA03 != null) {
            Preconditions.checkState(objA03 != BaseModel.A00);
            return AnonymousClass001.A01(objA03);
        }
        int intValue = isValid() ? getIntValue(i) : 0;
        A0U(i, Integer.valueOf(intValue));
        return intValue;
    }

    public final long A0G(int i) {
        Object objA03 = A03(this, 0L, i);
        if (objA03 != null) {
            Preconditions.checkState(AbstractC93744aC.A1X(objA03, BaseModel.A00));
            return AnonymousClass001.A07(objA03);
        }
        long timeValue = isValid() ? getTimeValue(i) : 0L;
        A0U(i, Long.valueOf(timeValue));
        return timeValue;
    }

    public BaseModelWithTree A0H() {
        TWK twkA00;
        String strA0o;
        Class cls;
        int i;
        TWK twkA01;
        Class cls2;
        int i2;
        String str;
        Tree treeA1T;
        SCM scmA06;
        Class<SCV> cls3;
        int i3;
        String str2;
        if (this instanceof SCV) {
            SCV scv = (SCV) this;
            switch (scv.mTypeTag) {
                case -1904141351:
                    scmA06 = SCM.A05(scv);
                    cls3 = SCV.class;
                    i3 = -1904141351;
                    str2 = "PaginatedPeopleYouMayKnowFeedUnitUsersEdge";
                    break;
                case -1618873356:
                    scmA06 = SCM.A03(scv);
                    cls3 = SCV.class;
                    i3 = -1618873356;
                    str2 = "FeedUnitEdge";
                    break;
                case -1101815724:
                    scmA06 = SCM.A04(scv);
                    cls3 = SCV.class;
                    i3 = -1101815724;
                    str2 = "Image";
                    break;
                case -1069722697:
                    scmA06 = SCM.A06(scv);
                    cls3 = SCV.class;
                    i3 = -1069722697;
                    str2 = "Photo";
                    break;
                default:
                    return null;
            }
            SCV scv2 = (SCV) scmA06.A1T(str2, cls3, i3);
            scv2.A00 = scmA06.A00;
            return scv2;
        }
        if (this instanceof GraphQLTextWithEntities) {
            twkA01 = SCR.A00((GraphQLTextWithEntities) this);
            cls2 = GraphQLTextWithEntities.class;
            i2 = -618821372;
            str = "TextWithEntities";
        } else {
            if (this instanceof GraphQLStoryAttachment) {
                SCM scmA02 = SCM.A02((GraphQLStoryAttachment) this);
                GraphQLStoryAttachment graphQLStoryAttachment = (GraphQLStoryAttachment) scmA02.A1T("StoryAttachment", GraphQLStoryAttachment.class, 23431254);
                graphQLStoryAttachment.A00 = (C59558TsN) scmA02.A00;
                return graphQLStoryAttachment;
            }
            if (this instanceof GraphQLStory) {
                SCM scmA01 = SCM.A01((GraphQLStory) this);
                GraphQLStory graphQLStory = (GraphQLStory) scmA01.A1T("Story", GraphQLStory.class, -541423194);
                graphQLStory.A00 = (C59558TsN) scmA01.A00;
                return graphQLStory;
            }
            if (this instanceof GraphQLPaginatedPeopleYouMayKnowFeedUnit) {
                SCM scmA00 = SCM.A00((GraphQLPaginatedPeopleYouMayKnowFeedUnit) this);
                GraphQLPaginatedPeopleYouMayKnowFeedUnit graphQLPaginatedPeopleYouMayKnowFeedUnit = (GraphQLPaginatedPeopleYouMayKnowFeedUnit) scmA00.A1T("PaginatedPeopleYouMayKnowFeedUnit", GraphQLPaginatedPeopleYouMayKnowFeedUnit.class, -349827108);
                graphQLPaginatedPeopleYouMayKnowFeedUnit.A00 = (C59558TsN) scmA00.A00;
                return graphQLPaginatedPeopleYouMayKnowFeedUnit;
            }
            if (this instanceof GraphQLPageRecommendationsTag) {
                twkA01 = SCQ.A02((GraphQLPageRecommendationsTag) this);
                cls2 = GraphQLPageRecommendationsTag.class;
                i2 = 302031534;
                str = "PageRecommendationsTag";
            } else {
                if (!(this instanceof GraphQLPage)) {
                    if (this instanceof GraphQLObjectWithAsset3D) {
                        twkA00 = SCQ.A00((GraphQLObjectWithAsset3D) this);
                        strA0o = TWK.A0o(twkA00);
                        AbstractC56225RyY.A1G(strA0o);
                        cls = GraphQLObjectWithAsset3D.class;
                        i = 1514536544;
                    } else if (this instanceof GraphQLFeedback) {
                        twkA01 = SCP.A01((GraphQLFeedback) this);
                        cls2 = GraphQLFeedback.class;
                        i2 = -1096498488;
                        str = "Feedback";
                    } else {
                        twkA00 = SCP.A00((GraphQLEntity) this);
                        strA0o = TWK.A0o(twkA00);
                        AbstractC56225RyY.A1G(strA0o);
                        cls = GraphQLEntity.class;
                        i = 440617967;
                    }
                    treeA1T = twkA00.A1T(strA0o, cls, i);
                    return (BaseModelWithTree) treeA1T;
                }
                twkA01 = SCQ.A01((GraphQLPage) this);
                cls2 = GraphQLPage.class;
                i2 = 423427227;
                str = "Page";
            }
        }
        treeA1T = twkA01.A1T(str, cls2, i2);
        return (BaseModelWithTree) treeA1T;
    }

    public BaseModelWithTree A0I() {
        TWK twkA01;
        Class cls;
        int i;
        String str;
        SCM scmA06;
        Class<SCV> cls2;
        int i2;
        String str2;
        if (this instanceof SCV) {
            SCV scv = (SCV) this;
            switch (scv.mTypeTag) {
                case -1904141351:
                    scmA06 = SCM.A05(scv);
                    cls2 = SCV.class;
                    i2 = -1904141351;
                    str2 = "PaginatedPeopleYouMayKnowFeedUnitUsersEdge";
                    break;
                case -1618873356:
                    scmA06 = SCM.A03(scv);
                    cls2 = SCV.class;
                    i2 = -1618873356;
                    str2 = "FeedUnitEdge";
                    break;
                case -1101815724:
                    return SCM.A04(scv).A1x();
                case -1069722697:
                    scmA06 = SCM.A06(scv);
                    cls2 = SCV.class;
                    i2 = -1069722697;
                    str2 = "Photo";
                    break;
                default:
                    return null;
            }
            SCV scv2 = (SCV) scmA06.A1S(str2, cls2, i2);
            scv2.A00 = scmA06.A00;
            return scv2;
        }
        if (this instanceof GraphQLTextWithEntities) {
            return SCR.A00((GraphQLTextWithEntities) this).A1v();
        }
        if (this instanceof GraphQLStoryAttachment) {
            return SCM.A02((GraphQLStoryAttachment) this).A1w();
        }
        if (this instanceof GraphQLStory) {
            return SCM.A01((GraphQLStory) this).A1v();
        }
        if (this instanceof GraphQLPaginatedPeopleYouMayKnowFeedUnit) {
            SCM scmA00 = SCM.A00((GraphQLPaginatedPeopleYouMayKnowFeedUnit) this);
            GraphQLPaginatedPeopleYouMayKnowFeedUnit graphQLPaginatedPeopleYouMayKnowFeedUnit = (GraphQLPaginatedPeopleYouMayKnowFeedUnit) scmA00.A1S("PaginatedPeopleYouMayKnowFeedUnit", GraphQLPaginatedPeopleYouMayKnowFeedUnit.class, -349827108);
            graphQLPaginatedPeopleYouMayKnowFeedUnit.A00 = (C59558TsN) scmA00.A00;
            return graphQLPaginatedPeopleYouMayKnowFeedUnit;
        }
        if (this instanceof GraphQLPageRecommendationsTag) {
            twkA01 = SCQ.A02((GraphQLPageRecommendationsTag) this);
            cls = GraphQLPageRecommendationsTag.class;
            i = 302031534;
            str = "PageRecommendationsTag";
        } else if (this instanceof GraphQLPage) {
            twkA01 = SCQ.A01((GraphQLPage) this);
            cls = GraphQLPage.class;
            i = 423427227;
            str = "Page";
        } else {
            if (this instanceof GraphQLObjectWithAsset3D) {
                SCQ scqA00 = SCQ.A00((GraphQLObjectWithAsset3D) this);
                String strA0o = TWK.A0o(scqA00);
                AbstractC56225RyY.A1G(strA0o);
                return (BaseModelWithTree) scqA00.A1S(strA0o, GraphQLObjectWithAsset3D.class, 1514536544);
            }
            if (!(this instanceof GraphQLFeedback)) {
                return SCP.A00((GraphQLEntity) this).A1v();
            }
            twkA01 = SCP.A01((GraphQLFeedback) this);
            cls = GraphQLFeedback.class;
            i = -1096498488;
            str = "Feedback";
        }
        return (BaseModelWithTree) twkA01.A1S(str, cls, i);
    }

    public final BaseModelWithTree A0J(int i) {
        return A0M(GraphQLTextWithEntities.class, i, -618821372);
    }

    public final BaseModelWithTree A0K(int i) {
        return A0M(C56522SCd.class, i, -1954025168);
    }

    public final BaseModelWithTree A0L(int i) {
        return A0M(SCV.class, i, -1101815724);
    }

    public final BaseModelWithTree A0M(Class cls, int i, int i2) {
        Object obj = BaseModel.A00;
        Object objA03 = A03(this, obj, i);
        BaseModelWithTree baseModelWithTree = null;
        if (objA03 != obj) {
            if (objA03 != null) {
                return (BaseModelWithTree) objA03;
            }
            if (isValid()) {
                TreeJNI tree = null;
                try {
                    tree = getTree(i, cls, i2);
                } catch (Exception e) {
                    C18960nH.A0A(cls, "getTreeModel() failure", e, C18N.A1Z());
                }
                baseModelWithTree = (BaseModelWithTree) tree;
            }
            A0U(i, baseModelWithTree);
        }
        return baseModelWithTree;
    }

    public final ImmutableList A0N(int i, Class cls, int i2) {
        ImmutableList immutableListM410of;
        Object objA03 = A03(this, ImmutableList.m410of(), i);
        if (objA03 == BaseModel.A00) {
            return ImmutableList.m410of();
        }
        if (objA03 != null) {
            return (ImmutableList) objA03;
        }
        if (isValid()) {
            try {
                immutableListM410of = getTreeList(i, cls, i2);
                if (immutableListM410of == null) {
                    immutableListM410of = ImmutableList.m410of();
                }
            } catch (Exception e) {
                C18960nH.A0A(cls, "getTreeModelList() failure", e, C18N.A1Z());
                immutableListM410of = ImmutableList.m410of();
            }
        } else {
            immutableListM410of = ImmutableList.m410of();
        }
        A0U(i, immutableListM410of);
        return immutableListM410of;
    }

    public final ImmutableList A0O(Enum r3, int i) {
        Object objA03 = A03(this, ImmutableList.m410of(), i);
        if (objA03 == BaseModel.A00) {
            return ImmutableList.m410of();
        }
        if (objA03 != null) {
            return (ImmutableList) objA03;
        }
        ImmutableList immutableListA00 = isValid() ? AbstractC121845oS.A00(getStringList(i), r3) : ImmutableList.m410of();
        A0U(i, immutableListA00);
        return immutableListA00;
    }

    public final Enum A0P(Enum r3, int i) {
        Object objA03 = A03(this, r3, i);
        if (objA03 == BaseModel.A00) {
            return r3;
        }
        if (objA03 != null) {
            return (Enum) objA03;
        }
        Enum enumA00 = isValid() ? EnumHelper.A00(getString(i), r3) : r3;
        A0U(i, enumA00);
        return enumA00;
    }

    public final Object A0Q(int i) {
        TreeJNI tree;
        int iA00;
        Class clsA00;
        Object obj = BaseModel.A00;
        Object objA03 = A03(this, obj, i);
        TreeJNI treeJNIReinterpret = null;
        if (objA03 != obj) {
            if (objA03 != null) {
                return objA03;
            }
            if (isValid() && (tree = getTree(i, TreeJNI.class, 0)) != null && (clsA00 = AbstractC47155MdJ.A00((iA00 = AbstractC58474THx.A00(tree.getTypeName())))) != null) {
                treeJNIReinterpret = tree.reinterpret(clsA00, iA00);
            }
            A0U(i, treeJNIReinterpret);
        }
        return treeJNIReinterpret;
    }

    public final String A0R() {
        return A0T(3373707);
    }

    public final String A0S() {
        return A0T(3355);
    }

    public final String A0T(int i) {
        Object obj = BaseModel.A00;
        Object objA03 = A03(this, obj, i);
        if (objA03 == obj) {
            return null;
        }
        if (objA03 != null) {
            return (String) objA03;
        }
        String string = isValid() ? getString(i) : null;
        A0U(i, string);
        return string;
    }

    public final void A0U(int i, Object obj) {
        if (i == 571038893 && (obj instanceof Long)) {
            this.A00 = obj;
        }
        Object[] objArr = super.A00;
        if (objArr != null) {
            int iA0D = A0D(i);
            if (iA0D >= 0) {
                if (obj == null) {
                    obj = BaseModel.A00;
                }
                objArr[iA0D] = obj;
                return;
            }
            return;
        }
        SparseArray sparseArray = this.A01;
        Preconditions.checkNotNull(sparseArray);
        synchronized (sparseArray) {
            if (obj == null) {
                obj = BaseModel.A00;
                sparseArray.put(i, obj);
            } else {
                sparseArray.put(i, obj);
            }
        }
    }

    public final boolean A0V(int i) {
        Object objA03 = A03(this, Boolean.FALSE, i);
        if (objA03 != null) {
            Preconditions.checkState(objA03 != BaseModel.A00);
            return AnonymousClass001.A1U(objA03);
        }
        boolean booleanValue = isValid() ? getBooleanValue(i) : false;
        A0U(i, Boolean.valueOf(booleanValue));
        return booleanValue;
    }
}
