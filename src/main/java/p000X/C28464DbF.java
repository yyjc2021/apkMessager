package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.DbF */
/* loaded from: classes6.dex */
public final class C28464DbF implements InterfaceC22277Aix {

    /* renamed from: $t */
    public final int f1377$t;
    public final Object A00;

    public C28464DbF(Object obj, int i) {
        this.f1377$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22277Aix
    public final void CO1(List list) {
        switch (this.f1377$t) {
            case 0:
                C24750yX.A0G(list, 0);
                DHY dhy = (DHY) this.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((Reaction) it.next()).A01);
                }
                String[] strArrA1b = C18N.A1b(arrayListA1R, 0);
                CallerContext callerContext = DHY.A0e;
                dhy.A0c = strArrA1b;
                Object[] objArrCopyOf = Arrays.copyOf(strArrA1b, strArrA1b.length);
                C24750yX.A0C(objArrCopyOf);
                String[] strArr = (String[]) objArrCopyOf;
                dhy.A0b = strArr;
                int length = strArr.length;
                dhy.A0d = new boolean[length];
                CL1[] cl1Arr = new CL1[length];
                for (int i = 0; i < length; i++) {
                    cl1Arr[i] = CL1.A03;
                }
                dhy.A0a = cl1Arr;
                DHY.A03(dhy);
                break;
            case 1:
                C24750yX.A0G(list, 0);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Uri uriA01 = ((C120335lm) C273418w.A0D(((C28430DaN) this.A00).A01)).A01(((Reaction) it2.next()).A01, null);
                    if (uriA01 != null) {
                        AbstractC54061QnR.A04(new BufferedInputStream(new FileInputStream(uriA01.getPath())), uriA01.getPath());
                    }
                }
                break;
            case 2:
                C24750yX.A0G(list, 0);
                A2C a2c = (A2C) this.A00;
                a2c.A0M = AnonymousClass001.A0v(list);
                a2c.A0K = AnonymousClass001.A0v(list);
                A2C.A01(a2c);
                break;
        }
    }
}
