package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1ZQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1ZQ {
    public int A00;
    public boolean A01;
    public final FbUserSession A02;
    public final Object A03;
    public final String A04;
    public final Object[] A05;
    public final String[] A06;
    public final /* synthetic */ C1ZL A07;

    public C1ZQ(FbUserSession fbUserSession, C1ZL c1zl, Object obj, String str, Object[] objArr, String[] strArr) {
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(strArr, 5);
        this.A07 = c1zl;
        this.A02 = fbUserSession;
        this.A04 = str;
        this.A06 = strArr;
        this.A03 = obj;
        this.A05 = objArr;
    }

    public static final boolean A00(String str, String[] strArr, int i) {
        Iterable iterableA09 = AbstractC066207a.A09(i, strArr.length);
        if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
            Iterator it = iterableA09.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(strArr[((AbstractC09700Me) it).A00()], str)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void A01() {
        if (!this.A01) {
            this.A00 = C1ZL.A00(this.A07, this.A03, "run_all_ops", this.A05, this.A06, this.A00);
            this.A01 = true;
        }
        AbstractC14480df.A00();
    }

    public void A02(Runnable runnable, String str) {
        String[] strArr = this.A06;
        if (A00(str, strArr, this.A00)) {
            return;
        }
        C1ZL c1zl = this.A07;
        this.A00 = C1ZL.A00(c1zl, this.A03, str, this.A05, strArr, this.A00);
        AbstractC14480df.A01(AbstractC10760Rg.A0Z("StartOp:", c1zl.A05(str)));
        runnable.run();
        AbstractC14480df.A00();
        this.A00++;
        ((C1HN) c1zl.A02.A00.get()).A07.getAndAdd(1);
    }

    public void A03(String str) {
        String[] strArr = this.A06;
        boolean zA00 = A00(str, strArr, this.A00);
        C1ZL c1zl = this.A07;
        if (zA00) {
            return;
        }
        int iA00 = C1ZL.A00(c1zl, this.A03, str, this.A05, strArr, this.A00);
        this.A00 = iA00;
        this.A00 = iA00 + 1;
        ((C1HN) c1zl.A02.A00.get()).A07.getAndAdd(1);
    }

    public final void finalize() {
        int iA03 = C0DX.A03(-128940827);
        if (!this.A01) {
            C18960nH.A0N("StartOpDispatcherImpl", "Sequence %s's complete() was not invoked!", this.A04);
        }
        C0DX.A09(-33264608, iA03);
    }
}
