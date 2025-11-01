package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.messaging.media.folder.LoadFolderParams;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.picker.MediaPickerTitleView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbImageButton;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JXR {
    public Context A00;
    public ViewGroup A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public Folder A06;
    public MediaPickerEnvironment A07;
    public InterfaceC44604KzO A08;
    public JM1 A09;
    public JM2 A0A;
    public J6H A0B;
    public C40260J7a A0C;
    public C40880JWj A0D;
    public MigColorScheme A0E;
    public FbImageButton A0F;
    public Integer A0G;
    public List A0H;
    public List A0I;

    public static void A00(Folder folder, JXR jxr, Integer num) {
        RecyclerView recyclerView;
        String string;
        if (Objects.equal(jxr.A06, folder) && jxr.A0G == num) {
            return;
        }
        jxr.A06 = folder;
        jxr.A0G = num;
        C40260J7a c40260J7a = jxr.A0C;
        if (c40260J7a != null) {
            if (jxr.A07.A0F) {
                string = "";
            } else if (folder == null) {
                string = jxr.A01.getContext().getString(num == C0RG.A01 ? 2132027133 : 2132027161);
            } else {
                string = folder.A03;
            }
            c40260J7a.A03.setText(string);
        }
        JM2 jm2 = jxr.A0A;
        if (jm2 != null) {
            Folder folder2 = jxr.A06;
            C41999JtV c41999JtV = jm2.A00;
            JXR jxr2 = c41999JtV.A0P;
            if (jxr2 != null && (recyclerView = c41999JtV.A06) != null) {
                int height = recyclerView.getHeight();
                InterfaceC44604KzO interfaceC44604KzO = jxr2.A08;
                if (interfaceC44604KzO != null) {
                    interfaceC44604KzO.Cxj(height);
                }
            }
            JXS jxs = c41999JtV.A0S;
            if (jxs != null && c41999JtV.A0O.A0F) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) jxs.A00.A0K;
                if (linearLayoutManager != null) {
                    linearLayoutManager.CuE(1, 0);
                }
                String string2 = folder2 == null ? c41999JtV.A03.getResources().getString(2132027161) : folder2.A03;
                c41999JtV.A0b = string2;
                Preconditions.checkNotNull(c41999JtV.A05);
                c41999JtV.A05.setText(string2);
                c41999JtV.A05.setVisibility(0);
            }
            C41999JtV.A01(c41999JtV);
            JXS jxs2 = c41999JtV.A0S;
            if (jxs2 != null) {
                jxs2.A01(true);
            }
        }
    }

    public void A01() {
        JM0 jm0;
        JM1 jm1;
        InterfaceC44521Ky3 interfaceC44521Ky3;
        J6H j6h = this.A0B;
        if (j6h != null && !j6h.A07 && (jm0 = j6h.A05) != null && (jm1 = jm0.A00.A09) != null && (interfaceC44521Ky3 = jm1.A00.A0Q) != null && interfaceC44521Ky3.BW5()) {
            j6h.A07 = true;
            MediaPickerEnvironment mediaPickerEnvironment = j6h.A04;
            boolean z = !mediaPickerEnvironment.A0N;
            boolean z2 = !mediaPickerEnvironment.A0O;
            LoadFolderParams loadFolderParams = new LoadFolderParams();
            loadFolderParams.A00 = z;
            loadFolderParams.A01 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            j6h.A03 = loadFolderParams;
            C0M4 c0m4 = j6h.A02;
            ((C48Q) c0m4.get()).A01 = new C37824HyJ(j6h);
            ((C48Q) c0m4.get()).DCN(j6h.A03);
        }
        MediaPickerEnvironment mediaPickerEnvironment2 = this.A07;
        if (mediaPickerEnvironment2.A0M) {
            if (this.A0D == null) {
                Context context = this.A01.getContext();
                PackageManager packageManager = context.getPackageManager();
                C06D.A02(packageManager);
                this.A0D = new C40880JWj(context, packageManager, mediaPickerEnvironment2.A0N, false);
            }
            List list = this.A0H;
            list.clear();
            list.addAll(this.A0D.A00());
            if (list.isEmpty()) {
                return;
            }
            InterfaceC44604KzO interfaceC44604KzO = this.A08;
            if (interfaceC44604KzO != null) {
                interfaceC44604KzO.Cyv(list);
            }
            C40260J7a c40260J7a = this.A0C;
            if (c40260J7a != null) {
                MediaPickerTitleView mediaPickerTitleView = c40260J7a.A03;
                mediaPickerTitleView.A04(true);
                mediaPickerTitleView.setClickable(true);
            }
        }
    }
}
