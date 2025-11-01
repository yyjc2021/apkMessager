package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.GTg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34452GTg implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ FNA A02;
    public final /* synthetic */ C32914Feh A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public DialogInterfaceOnClickListenerC34452GTg(Context context, ThreadSummary threadSummary, FNA fna, C32914Feh c32914Feh, String str, String str2) {
        this.A03 = c32914Feh;
        this.A00 = context;
        this.A01 = threadSummary;
        this.A02 = fna;
        this.A05 = str;
        this.A04 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        String strA0g;
        C32914Feh c32914Feh = this.A03;
        AbstractC40547JIo.A00(this.A00, c32914Feh.A01, EnumC32499FMr.A03, null, HJK.A00, HKW.A00);
        C34447GSv c34447GSv = c32914Feh.A03;
        ThreadKey threadKeyA0O = ECI.A0O(this.A01);
        FNA fna = this.A02;
        long j = Long.parseLong(this.A05);
        String str = this.A04;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34447GSv.A01), "messenger_wellbeing_supervised_block_prevent_family_center_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(C34447GSv.A00(threadKeyA0O, c34447GSv), Property.SYMBOL_Z_ORDER_SOURCE);
            c62112rgA0A.A5q(fna.A01(), "entry_point");
            c62112rgA0A.A0F("source_owner");
            if (threadKeyA0O == null) {
                strA0g = "";
            } else {
                strA0g = C18O.A0g(threadKeyA0O);
                if (strA0g == null) {
                    strA0g = "";
                }
                if (strA0g == null) {
                }
            }
            c62112rgA0A.A7f("thread_id", strA0g);
            c62112rgA0A.A6X("other_user_id", Long.valueOf(j));
            c62112rgA0A.A7f(TraceFieldType.RequestID, str);
            c62112rgA0A.Beo();
        }
    }
}
