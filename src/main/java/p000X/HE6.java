package p000X;

import android.widget.BaseAdapter;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class HE6 implements Runnable {
    public static final String __redex_internal_original_name = "NeueContactPickerFragment$11";
    public final /* synthetic */ G2S A00;
    public final /* synthetic */ C30601EVp A01;
    public final /* synthetic */ ListenableFuture A02;

    public HE6(G2S g2s, C30601EVp c30601EVp, ListenableFuture listenableFuture) {
        this.A01 = c30601EVp;
        this.A02 = listenableFuture;
        this.A00 = g2s;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        InterfaceC36419HRz interfaceC36419HRz;
        try {
            Boolean bool = (Boolean) this.A02.get();
            G2S g2s = this.A00;
            boolean zBooleanValue = bool.booleanValue();
            C30601EVp c30601EVp = g2s.A02;
            ContactPickerParams contactPickerParams = c30601EVp.A0F;
            if (contactPickerParams.A0F) {
                g2s.A01.A01(zBooleanValue);
                return;
            }
            if (!contactPickerParams.A0K && (interfaceC36419HRz = g2s.A00) != null && c30601EVp.A0E.A00(interfaceC36419HRz) != null) {
                ThreadKey threadKeyA00 = c30601EVp.A0E.A00(interfaceC36419HRz);
                ImmutableList immutableList = c30601EVp.A0F.A07;
                if (immutableList != null && !immutableList.isEmpty() && c30601EVp.A0F.A07.contains(threadKeyA00)) {
                    return;
                }
            }
            ContactPickerParams contactPickerParams2 = c30601EVp.A0F;
            boolean z2 = contactPickerParams2.A0E;
            AbstractC34804Gfb abstractC34804Gfb = g2s.A01;
            if (z2 == abstractC34804Gfb.A01) {
                z = zBooleanValue != abstractC34804Gfb.A02();
            }
            abstractC34804Gfb.A01 = z2;
            abstractC34804Gfb.A01(zBooleanValue);
            FL0 fl0 = contactPickerParams2.A03;
            if (fl0 == FL0.MONTAGE_AUDIENCE || fl0 == FL0.NOTES) {
                abstractC34804Gfb.A02 = true;
            }
            if (z) {
                AbstractC17590kg.A00((BaseAdapter) c30601EVp.A0C.get(), -757450032);
            }
        } catch (InterruptedException | ExecutionException unused) {
            throw AnonymousClass001.A0T("Get rowPickedFuture failed");
        }
    }
}
