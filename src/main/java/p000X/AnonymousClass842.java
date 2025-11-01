package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.livelocation.static_map.LocationMapCardDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;

/* renamed from: X.842, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass842 implements InterfaceC22350AkB {
    public static final Set A03;
    public static final Set A04;
    public static final Set A05;
    public final Fragment A00;
    public final ThreadKey A01;
    public final C4H5 A02;

    static {
        Set setA07 = AbstractC23750vr.A07("xma_live_location_sharing", "xma_e2ee_live_location_sharing");
        A04 = setA07;
        Set setA072 = AbstractC23750vr.A07("xma_static_location_sharing", "xma_static_location_sharing_v2");
        A05 = setA072;
        A03 = AbstractC061104s.A00(setA072, setA07);
    }

    @NeverInline
    public AnonymousClass842(Fragment fragment, ThreadKey threadKey, C4H5 c4h5) {
        C18Q.A0W(threadKey, fragment, c4h5);
        this.A01 = threadKey;
        this.A00 = fragment;
        this.A02 = c4h5;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        LocationMapCardDialogFragment locationMapCardDialogFragment;
        Fragment fragment;
        C32879Fdt c32879FdtA00;
        Bundle bundle;
        int iA04 = AbstractC93754aD.A04(c113955Wf, c130906Du, 1);
        C1BN.A0A();
        String str = c130906Du.A06;
        if (A04.contains(str)) {
            ThreadKey threadKey = this.A01;
            if (!threadKey.A1S() && (!C24750yX.areEqual(str, "xma_e2ee_live_location_sharing") || !C18N.A1X(C1CO.A08(), 36320502608052673L))) {
                return false;
            }
            Uri uri = c130906Du.A01;
            if (uri != null) {
                List listA0w = C18O.A0w(C24750yX.A03(uri), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                if (listA0w.size() == iA04) {
                    Double dA0j = AbstractC18190lo.A0j((String) AbstractC12100Xa.A0U(listA0w));
                    Double dA0j2 = AbstractC18190lo.A0j((String) AbstractC12100Xa.A0W(listA0w));
                    if (dA0j != null && dA0j2 != null) {
                        G6d g6d = LocationMapCardDialogFragment.A0F;
                        String str2 = c113955Wf.A0E;
                        String str3 = c113955Wf.A0D;
                        String str4 = c113955Wf.A0F;
                        double dDoubleValue = dA0j.doubleValue();
                        double dDoubleValue2 = dA0j2.doubleValue();
                        C9YT c9yt = C9YT.A03;
                        locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                        Bundle bundleA00 = g6d.A00(str2, str3, str4, dDoubleValue, dDoubleValue2);
                        bundleA00.putParcelable("threadKey", threadKey);
                        bundleA00.putSerializable(AbstractC36434HSp.A00(21), c9yt);
                        locationMapCardDialogFragment.setArguments(bundleA00);
                        fragment = this.A00;
                        c32879FdtA00 = AbstractC33083Fjf.A00(fragment);
                        bundle = locationMapCardDialogFragment.mArguments;
                        if (bundle == null) {
                            throw AnonymousClass001.A0L("Error configuring location map dialog");
                        }
                    }
                }
            }
            this.A02.ARf(new ActivateExtension(AbstractC33136FkZ.A00(new LiveLocationParams(threadKey, "xma"))));
            return true;
        }
        if (!A05.contains(str)) {
            return false;
        }
        ThreadKey threadKey2 = this.A01;
        if (!threadKey2.A15()) {
            throw AnonymousClass001.A0L("Static location should only be called for E2EE threads currently");
        }
        Uri uri2 = c130906Du.A00;
        if (uri2 != null && C24750yX.areEqual(uri2.getScheme(), "messenger") && C24750yX.areEqual(uri2.getHost(), "location_share")) {
            String queryParameter = uri2.getQueryParameter("lat");
            Double dA0j3 = queryParameter != null ? AbstractC18190lo.A0j(queryParameter) : null;
            String queryParameter2 = uri2.getQueryParameter("long");
            Double dA0j4 = queryParameter2 != null ? AbstractC18190lo.A0j(queryParameter2) : null;
            if (dA0j3 != null && dA0j4 != null) {
                G6d g6d2 = LocationMapCardDialogFragment.A0F;
                String str5 = c113955Wf.A0E;
                String str6 = c113955Wf.A0D;
                double dDoubleValue3 = dA0j3.doubleValue();
                double dDoubleValue4 = dA0j4.doubleValue();
                C9YT c9yt2 = C9YT.A05;
                locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                Bundle bundleA002 = g6d2.A00(str5, str6, null, dDoubleValue3, dDoubleValue4);
                bundleA002.putParcelable("threadKey", threadKey2);
                bundleA002.putSerializable(AbstractC36434HSp.A00(21), c9yt2);
                locationMapCardDialogFragment.setArguments(bundleA002);
                fragment = this.A00;
                c32879FdtA00 = AbstractC33083Fjf.A00(fragment);
                bundle = locationMapCardDialogFragment.mArguments;
                if (bundle == null) {
                    throw AnonymousClass001.A0L("Error configuring location map dialog");
                }
            }
        }
        C18960nH.A0E("LocationShareCtaHandler", "location share xma cta uri cannot be parsed, skipping");
        return false;
        c32879FdtA00.A00(bundle);
        locationMapCardDialogFragment.A0x(fragment.getChildFragmentManager(), "open_fullscreen_dialog");
        return true;
    }
}
