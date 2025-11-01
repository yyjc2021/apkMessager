package p000X;

import android.content.DialogInterface;
import android.widget.Button;
import com.facebook.messaging.search.edithistory.SearchClearAllHistoryDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* loaded from: classes7.dex */
public final class GUW implements DialogInterface.OnShowListener {

    /* renamed from: $t */
    public final int f1771$t;
    public final Object A00;
    public final Object A01;

    public GUW(Object obj, Object obj2, int i) {
        this.f1771$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0022  */
    @Override // android.content.DialogInterface.OnShowListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onShow(DialogInterface dialogInterface) {
        Button button;
        C273418w c273418w;
        MigColorScheme migColorSchemeA0o;
        boolean z;
        switch (this.f1771$t) {
            case 0:
                button = ((DialogInterfaceC37358Hog) this.A00).A00.A0K;
                c273418w = ((GS6) this.A01).A02;
                migColorSchemeA0o = AbstractC165627oS.A0o(c273418w);
                button.setTextColor(migColorSchemeA0o.B98());
                return;
            case 1:
                button = ((DialogInterfaceC37358Hog) this.A00).A00.A0K;
                c273418w = (C273418w) this.A01;
                migColorSchemeA0o = AbstractC165627oS.A0o(c273418w);
                button.setTextColor(migColorSchemeA0o.B98());
                return;
            case 2:
                button = ((DialogInterfaceC37358Hog) this.A00).A00.A0K;
                migColorSchemeA0o = ((SearchClearAllHistoryDialogFragment) this.A01).A01;
                if (migColorSchemeA0o == null) {
                    AbstractC22352AkD.A15();
                    throw C0RU.createAndThrow();
                }
                button.setTextColor(migColorSchemeA0o.B98());
                return;
            default:
                if (dialogInterface != null) {
                    C32823Fcq c32823Fcq = (C32823Fcq) this.A01;
                    int size = ((List) this.A00).size();
                    Button button2 = ((DialogInterfaceC37358Hog) dialogInterface).A00.A0K;
                    if (button2 != null) {
                        int i = c32823Fcq.A00;
                        if (i >= 0) {
                            z = i < size;
                        }
                        button2.setEnabled(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
