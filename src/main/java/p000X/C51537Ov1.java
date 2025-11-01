package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.rtc.incall.impl.effect.uicontrol.PickerLayoutManager;
import com.facebook.messaging.rtc.incall.impl.effect.uicontrol.PickerList;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ov1 */
/* loaded from: classes10.dex */
public final class C51537Ov1 extends C4K7 implements CallerContextable {
    public static final String __redex_internal_original_name = "PickerAdapter";
    public Integer A00;
    public final ArrayList A01 = AnonymousClass001.A0t();
    public final QF8 A02;

    public C51537Ov1(QF8 qf8) {
        this.A02 = qf8;
    }

    public static void A00(QF8 qf8, PickerList pickerList) {
        pickerList.setImportantForAccessibility(1);
        Context context = pickerList.getContext();
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(context, 0, false);
        pickerLayoutManager.A0j();
        pickerLayoutManager.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
        pickerLayoutManager.A01 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
        pickerList.A1G(pickerLayoutManager);
        C51537Ov1 c51537Ov1 = new C51537Ov1(qf8);
        pickerList.A00 = c51537Ov1;
        pickerList.A19(c51537Ov1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0019  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C44C c44c, int i) {
        boolean z;
        C24750yX.A0G(c44c, 0);
        ViewOnClickListenerC51551OvH viewOnClickListenerC51551OvH = (ViewOnClickListenerC51551OvH) c44c;
        PickerConfiguration.ItemConfiguration itemConfiguration = (PickerConfiguration.ItemConfiguration) AbstractC50863Ofy.A0n(this.A01, i);
        Integer num = this.A00;
        if (num != null) {
            z = i == num.intValue();
        }
        C24750yX.A0G(itemConfiguration, 0);
        viewOnClickListenerC51551OvH.A04 = Integer.valueOf(i);
        viewOnClickListenerC51551OvH.A02 = itemConfiguration;
        byte[] bArr = itemConfiguration.mImageData;
        if (bArr != null) {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            C37093HiQ c37093HiQ = new C37093HiQ(viewOnClickListenerC51551OvH.A0I.getResources(), bitmapDecodeByteArray);
            c37093HiQ.A01(AbstractC36435HSq.A01(Math.max(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight())));
            viewOnClickListenerC51551OvH.A01.setImageDrawable(c37093HiQ);
        }
        viewOnClickListenerC51551OvH.A00.setVisibility(z ? 0 : 8);
        QF8 qf8 = this.A02;
        C24750yX.A0G(qf8, 0);
        viewOnClickListenerC51551OvH.A03 = qf8;
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        Context context = viewGroup.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e06de, viewGroup, false);
        C24750yX.A0C(viewInflate);
        viewInflate.setVisibility(8);
        List list = C44C.A0J;
        C24750yX.A0C(context);
        ViewOnClickListenerC51551OvH viewOnClickListenerC51551OvH = new ViewOnClickListenerC51551OvH(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b1147);
        C24750yX.A0C(viewFindViewById);
        viewOnClickListenerC51551OvH.A01 = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b1146);
        C24750yX.A0C(viewFindViewById2);
        viewOnClickListenerC51551OvH.A00 = viewFindViewById2;
        viewInflate.setOnClickListener(viewOnClickListenerC51551OvH);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return viewOnClickListenerC51551OvH;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.size();
    }
}
