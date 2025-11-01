package p000X;

import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesException;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.tigon.TigonErrorException;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public abstract class L8K implements GraphQLService.DataCallbacks {
    public int A00;
    public Class A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public L8K(InterfaceC93174Yd interfaceC93174Yd) {
        boolean z;
        String str;
        Class<TreeJNI> cls;
        C84783ws c84783ws = (C84783ws) interfaceC93174Yd;
        boolean z2 = c84783ws.A0A;
        if (!z2) {
            z = c84783ws.A0B;
        }
        this.A03 = z;
        if (z2) {
            str = null;
        } else {
            str = c84783ws.A06;
            if (str == null) {
                str = "";
            }
        }
        this.A02 = str;
        if (z2) {
            cls = null;
        } else {
            cls = c84783ws.A05;
            if (cls == null || !TreeJNI.class.isAssignableFrom(cls)) {
                cls = TreeJNI.class;
            }
        }
        this.A01 = cls;
        this.A00 = c84783ws.A02;
        this.A04 = (c84783ws.A01 & 16) == 16;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public final void onError(TigonErrorException tigonErrorException, Summary summary) {
        Throwable c123815sG;
        if (GraphServicesExceptionMigrationAdapter.isGraphServicesExceptionEnabled) {
            c123815sG = new GraphServicesException(tigonErrorException, summary);
        } else if (summary == null || AbstractC29281Ij.A0A(summary.summary)) {
            c123815sG = new C123815sG(tigonErrorException, summary);
        } else {
            int i = summary.apiErrorCode;
            int i2 = summary.code;
            String str = summary.debugInfo;
            String str2 = summary.fbRequestId;
            String str3 = summary.description;
            boolean z = summary.requiresReauth;
            c123815sG = new LGD(new GraphQLError(null, summary.summary, str3, str2, str, null, i2, i, 0L, summary.isSilent, summary.isTransient, z), summary);
        }
        onError(c123815sG);
    }

    public abstract void onError(Throwable th);

    public abstract void onModelUpdate(Object obj, Summary summary);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onUpdate(Tree tree, Summary summary) {
        Object tree2;
        Tree tree3;
        Class clsA00;
        if (tree == null) {
            tree2 = null;
        } else {
            String str = this.A02;
            if (str == null) {
                tree3 = tree;
                tree2 = tree;
                if (this.A04) {
                    int iA00 = AbstractC58474THx.A00(tree3.getTypeName());
                    clsA00 = AbstractC47155MdJ.A00(iA00);
                    if (clsA00 == null) {
                        tree2 = ((TreeJNI) tree3).reinterpret(clsA00, iA00);
                    }
                }
            } else if (this.A03) {
                tree2 = ((TreeJNI) tree).getTreeList(str, this.A01, this.A00);
            } else if (this.A04) {
                Tree tree4 = tree.getTree(str);
                Preconditions.checkNotNull(tree4);
                tree3 = tree4;
                int iA002 = AbstractC58474THx.A00(tree3.getTypeName());
                clsA00 = AbstractC47155MdJ.A00(iA002);
                if (clsA00 == null) {
                }
            } else {
                tree2 = ((TreeJNI) tree).getTree(str, this.A01, this.A00);
            }
        }
        onModelUpdate(tree2, summary);
    }
}
