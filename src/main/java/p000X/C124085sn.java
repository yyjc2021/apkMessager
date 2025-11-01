package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.5sn */
/* loaded from: classes4.dex */
public final class C124085sn {
    public static final FolderNameDrawerFolderKey A0D;
    public static final FolderNameDrawerFolderKey A0E;
    public static final FolderNameDrawerFolderKey A0F;
    public static final FolderNameDrawerFolderKey A0G;
    public static final FolderNameDrawerFolderKey A0H;
    public static final SpecialDrawerFolderKey A0I;
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C4FL A09;
    public C124375tN A0A;
    public List A0B;
    public Set A0C;

    static {
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 1);
        SpecialDrawerFolderKey specialDrawerFolderKey = new SpecialDrawerFolderKey();
        specialDrawerFolderKey.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0I = specialDrawerFolderKey;
        A0G = new FolderNameDrawerFolderKey(EnumC28011By.A0V);
        A0H = new FolderNameDrawerFolderKey(EnumC28011By.A0d);
        A0D = new FolderNameDrawerFolderKey(EnumC28011By.A09);
        A0F = new FolderNameDrawerFolderKey(EnumC28011By.A0N);
        A0E = new FolderNameDrawerFolderKey(EnumC28011By.A0M);
    }

    public static final int A00(Function0 function0, int i) {
        if (AnonymousClass001.A1U(function0.invoke())) {
            return i;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(FbUserSession fbUserSession) {
        boolean z;
        C272118f.A01(68049);
        C24750yX.A0G(fbUserSession, 0);
        if (C34831en.A00()) {
            z = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229384047262L);
        }
        return !z;
    }
}
