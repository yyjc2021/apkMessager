package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.HashSet;

/* renamed from: X.1e0 */
/* loaded from: classes2.dex */
public final class C34471e0 {
    public final C0M4 A00 = new C271818c(65727);
    public final C4Hf A01 = new C4Hf() { // from class: X.1e1
        public C34481e1() {
        }

        @Override // p000X.InterfaceC883249o
        public boolean Bhy(EnumC34711eb enumC34711eb) {
            return false;
        }

        @Override // p000X.InterfaceC883249o
        public void Cg4(EnumC34711eb enumC34711eb) {
            C18N.A0I(this.A00.A00).DBI("FolderContentBinder", "Unsupported open tab action");
        }

        @Override // p000X.InterfaceC883249o
        public void Cg6(EnumC34711eb enumC34711eb, Integer num) {
            C18N.A0I(this.A00.A00).DBI("FolderContentBinder", "Unsupported open tab or scroll to top action");
        }
    };

    public C34491e2 A00() {
        Context contextA00 = FbInjector.A00();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        EnumC28011By enumC28011By = EnumC28011By.A0O;
        if (!hashSetA0x.contains("folderName")) {
            hashSetA0x = C18O.A0s("folderName", hashSetA0x);
        }
        C34491e2 c34491e2A02 = C34491e2.A02(new C70203Jt(enumC28011By, ThreadKey.A09(0L), ParcelableSecondaryData.A01, null, contextA00.getString(2132034190), hashSetA0x, true, false));
        c34491e2A02.A0a = new Runnable() { // from class: X.3WV
            public static final String __redex_internal_original_name = "FolderContentBinder$3";

            @Override // java.lang.Runnable
            public void run() {
                this.A00.A01.AGT();
            }
        };
        return c34491e2A02;
    }
}
