package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NG0 {
    public MXS A01;
    public Object[] A02 = new Object[8];
    public int A00 = 0;

    public static MXS A00(Object obj, Object obj2, Object[] objArr, int i) {
        int i2 = i ^ 1;
        Object obj3 = objArr[i2];
        obj3.getClass();
        MXS mxs = new MXS();
        mxs.A00 = obj;
        mxs.A01 = obj2;
        mxs.A02 = obj3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        objArr[i2] = obj2;
        return mxs;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r6v0 ??, r6v4 ??, r6v1 ??, r6v2 short[], r6v3 ??, r6v8 byte[], r6v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:553)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    public final p000X.C50206OGo A01() {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.NG0.A01():X.OGo");
    }

    public final void A02(Object obj, Object obj2) {
        int i = this.A00 + 1;
        Object[] objArrCopyOf = this.A02;
        int length = objArrCopyOf.length;
        int i2 = i + i;
        if (i2 > length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, AbstractC44815L6u.A02(length, i2));
            this.A02 = objArrCopyOf;
        }
        int i3 = this.A00;
        int i4 = i3 + i3;
        objArrCopyOf[i4] = obj;
        objArrCopyOf[i4 + 1] = obj2;
        this.A00 = i3 + 1;
    }
}
