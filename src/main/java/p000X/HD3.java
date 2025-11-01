package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.MarkerEditor;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HD3 implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowSectionsLoader$load$runnable$1";
    public final /* synthetic */ EnumC32463FLf A00;
    public final /* synthetic */ C32830Fcx A01;

    public HD3(EnumC32463FLf enumC32463FLf, C32830Fcx c32830Fcx) {
        this.A01 = c32830Fcx;
        this.A00 = enumC32463FLf;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        boolean z;
        try {
            C32830Fcx c32830Fcx = this.A01;
            EnumC32463FLf enumC32463FLf = this.A00;
            C33931FyK c33931FyK = (C33931FyK) C273418w.A0D(c32830Fcx.A03);
            FbUserSession fbUserSession = c32830Fcx.A01;
            C24750yX.A0G(fbUserSession, 0);
            if (enumC32463FLf != EnumC32463FLf.A02) {
                C273418w.A0C(c33931FyK.A00).markerStart(276892616);
                MarkerEditor markerEditorWithMarker = C273418w.A0C(c33931FyK.A00).withMarker(276892616);
                markerEditorWithMarker.annotate("surface", "broadcast_flow");
                markerEditorWithMarker.annotate("share_source", enumC32463FLf != null ? enumC32463FLf.analyticsName : null);
                markerEditorWithMarker.annotate("is_external_share_source", enumC32463FLf != null ? enumC32463FLf.isExternalShareSource : false);
                markerEditorWithMarker.markerEditingCompleted();
            }
            C02M.A05("BroadcastFlowSectionsLoader.loadSections", 1965844598);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList.Builder builder = ImmutableList.builder();
            InterfaceC36404HRe interfaceC36404HRe = c32830Fcx.A08;
            G6C g6cB0k = interfaceC36404HRe.B0k();
            C34416GQh c34416GQh = g6cB0k.A0G;
            if (c34416GQh.A0E || c34416GQh.A0C) {
                str = "Rooms";
            } else if (enumC32463FLf == EnumC32463FLf.A08) {
                str = "Memories";
            } else if (enumC32463FLf == EnumC32463FLf.A05) {
                C273418w.A0G(c32830Fcx.A06);
                str = C31351Sk.A01() ? "OSShare" : "BroadcastFlow";
            }
            Context context = c32830Fcx.A00;
            InterfaceC36313HNo interfaceC36313HNo = c32830Fcx.A07;
            ListenableFuture listenableFuture = c32830Fcx.A0F;
            ListenableFuture listenableFuture2 = c32830Fcx.A0G;
            ListenableFuture listenableFuture3 = c32830Fcx.A0C;
            Boolean bool = (Boolean) ECF.A1D(c32830Fcx.A0D);
            Boolean bool2 = (Boolean) ECF.A1D(c32830Fcx.A0E);
            if (!g6cB0k.A0r) {
                C273418w.A0D(c32830Fcx.A06);
                z = C31351Sk.A05(C18N.A1X(C1CO.A0A(fbUserSession), 36319944262303582L));
            }
            C33673Ftb c33673Ftb = (C33673Ftb) C1Y5.A00("com_facebook_messaging_sharing_broadcastflow_mutation_loader_plugins_interfaces_sectionsloader_BroadcastFlowSectionsLoaderInterfaceSpec", str, new Object[]{context, interfaceC36313HNo, interfaceC36404HRe, fbUserSession, hashSetA0x, enumC32463FLf, listenableFuture, listenableFuture2, listenableFuture3, bool, bool2, Boolean.valueOf(z), c32830Fcx.A0B, builder, c32830Fcx.A09, c32830Fcx.A0H});
            FTD ftd = new FTD();
            ftd.A00 = c33673Ftb;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32830Fcx.A0A = ftd;
            c33673Ftb.A00.A7W();
            C273418w.A0C(((C33931FyK) C273418w.A0D(c32830Fcx.A03)).A00).markerPoint(276892616, "rendered_cache_results");
            C02M.A00(266690341);
        } catch (Exception e) {
            C18960nH.A0J("BroadcastFlowSectionsLoader", "BroadcastFlowSectionsLoader failure", e);
            this.A01.A09.A01(e);
        }
    }
}
