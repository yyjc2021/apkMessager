package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.media.folder.LoadFolderParams;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class EXp extends C48Q implements CallerContextable {
    public static final CallerContext A04 = CallerContext.A06(EXp.class);
    public static final String __redex_internal_original_name = "LocalMediaFolderLoader";
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public H74 A03;

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        return AbstractC100334mJ.A00();
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("load_folder_params_key", (LoadFolderParams) obj);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, ECI.A0F(this.A02), A04, (BlueServiceOperationFactory) this.A00.get(), "load_local_folders", -722352369), true);
        return ECI.A0o(this.A01, this.A03, c1ezA00);
    }
}
