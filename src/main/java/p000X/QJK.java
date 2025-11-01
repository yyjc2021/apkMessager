package p000X;

import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QJK {
    public static final QJK A03;
    public QJK A00;
    public Runnable A01;
    public Executor A02;

    static {
        QJK qjk = new QJK();
        qjk.A01 = null;
        qjk.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qjk;
    }
}
