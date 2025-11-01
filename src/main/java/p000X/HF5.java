package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class HF5 implements Runnable {
    public static final String __redex_internal_original_name = "ChannelNotificationsAlertDialog$enableNotificationSetting$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ ViewGroup A02;
    public final /* synthetic */ GHY A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ ListenableFuture A05;

    public HF5(Context context, ViewGroup viewGroup, GHY ghy, MigColorScheme migColorScheme, ListenableFuture listenableFuture, int i) {
        this.A05 = listenableFuture;
        this.A00 = i;
        this.A03 = ghy;
        this.A02 = viewGroup;
        this.A04 = migColorScheme;
        this.A01 = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ViewGroup viewGroup;
        MigColorScheme migColorScheme;
        Resources resources;
        int i;
        C03R c03r = (C03R) AbstractC85763z2.A00(this.A05);
        if (c03r == null || !AnonymousClass001.A1U(c03r.first)) {
            return;
        }
        int i2 = this.A00;
        if (i2 == 0) {
            viewGroup = this.A02;
            migColorScheme = this.A04;
            resources = this.A01.getResources();
            i = 2132019922;
        } else {
            if (i2 != 5) {
                return;
            }
            viewGroup = this.A02;
            migColorScheme = this.A04;
            resources = this.A01.getResources();
            i = 2132019923;
        }
        ((C93834aM) AbstractC272018e.A07(AbstractC93734aB.A0B(viewGroup), 67082)).A03(viewGroup, migColorScheme, AbstractC93744aC.A0k(resources, i));
    }
}
