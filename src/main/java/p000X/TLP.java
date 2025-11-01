package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.contextmenu.ReactionsContextMenuPresenter;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TLP {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public MenuDialogParams A04;
    public ThreadSummary A05;
    public C1YE A06;
    public C205909pl A07;
    public ReactionsContextMenuPresenter A08;
    public ThemedReactionsActionDrawerPresenter A09;
    public boolean A0A;
    public Object A0B;
    public Object A0C;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0085, all -> 0x008b, TryCatch #1 {Exception -> 0x0085, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0055, B:22:0x0082, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(TLP tlp) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tlp.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tlp.A06;
            c1ye.A02("messaging.reactions.reactionsactionsdrawer.contextmenu.ReactionsContextMenuPresenter");
            try {
                try {
                    C4H2 c4h2 = tlp.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.ReactionsReactionsactionsdrawerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (T90.A00 != i || (bool = T90.A01) == null) ? T90.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = tlp.A02;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(147959);
                        if (C18N.A1X(C1CO.A08(), 36322246364515065L)) {
                            Context context = tlp.A01;
                            MenuDialogParams menuDialogParams = tlp.A04;
                            boolean z = tlp.A0A;
                            ThreadSummary threadSummary = tlp.A05;
                            int i2 = tlp.A00;
                            C205909pl c205909pl = tlp.A07;
                            C24750yX.A0G(context, 1);
                            C24750yX.A0G(c205909pl, 6);
                            ReactionsContextMenuPresenter reactionsContextMenuPresenter = new ReactionsContextMenuPresenter();
                            reactionsContextMenuPresenter.A01 = context;
                            reactionsContextMenuPresenter.A04 = menuDialogParams;
                            reactionsContextMenuPresenter.A07 = z;
                            reactionsContextMenuPresenter.A05 = threadSummary;
                            reactionsContextMenuPresenter.A00 = i2;
                            reactionsContextMenuPresenter.A06 = c205909pl;
                            reactionsContextMenuPresenter.A02 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tlp.A08 = reactionsContextMenuPresenter;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tlp.A0B = obj;
                    }
                } catch (Exception e) {
                    tlp.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tlp.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #0 {Exception -> 0x0079, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0055, B:22:0x0076, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(TLP tlp) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tlp.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tlp.A06;
            c1ye.A02("messaging.reactions.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter");
            try {
                try {
                    C4H2 c4h2 = tlp.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.ReactionsReactionsactionsdrawerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (T90.A00 != i || (bool = T90.A01) == null) ? T90.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = tlp.A02;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(147959);
                        if (ECG.A1a(C1CO.A08(), 36322246364515065L)) {
                            Context context = tlp.A01;
                            MenuDialogParams menuDialogParams = tlp.A04;
                            ThreadSummary threadSummary = tlp.A05;
                            C205909pl c205909pl = tlp.A07;
                            C18O.A1M(context, 1, c205909pl);
                            ThemedReactionsActionDrawerPresenter themedReactionsActionDrawerPresenter = new ThemedReactionsActionDrawerPresenter();
                            themedReactionsActionDrawerPresenter.A00 = context;
                            themedReactionsActionDrawerPresenter.A03 = menuDialogParams;
                            themedReactionsActionDrawerPresenter.A04 = threadSummary;
                            themedReactionsActionDrawerPresenter.A05 = c205909pl;
                            themedReactionsActionDrawerPresenter.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tlp.A09 = themedReactionsActionDrawerPresenter;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tlp.A0C = obj;
                    }
                } catch (Exception e) {
                    tlp.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tlp.A0C != C1Y5.A03;
    }
}
