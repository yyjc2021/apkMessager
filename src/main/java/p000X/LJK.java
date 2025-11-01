package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.stickers.model.StickerPack;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJK extends ArrayAdapter implements InterfaceC44135Krf {
    public Context A00;
    public C1D3 A01;
    public EnumC147146tj A02;
    public C47849MpK A03;
    public HashSet A04;
    public LinkedHashMap A05;
    public boolean A06;
    public boolean A07;

    public void A00(String str) {
        C1D3 c1d3 = this.A01;
        String lowerCase = str.toLowerCase(c1d3.A04());
        setNotifyOnChange(false);
        clear();
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            StickerPack stickerPack = (StickerPack) it.next();
            String str2 = stickerPack.A0C;
            if (str2 != null && str2.toLowerCase(c1d3.A04()).contains(lowerCase)) {
                add(stickerPack);
            }
        }
        sort(new LAc(this, 7));
        AbstractC17590kg.A00(this, -1123531252);
    }

    public void A01(LinkedHashMap linkedHashMap, List list, boolean z) {
        this.A05 = linkedHashMap;
        this.A06 = z;
        this.A07 = false;
        setNotifyOnChange(false);
        clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StickerPack stickerPack = (StickerPack) it.next();
            if (!this.A06 || this.A05.containsKey(stickerPack.A0B)) {
                add(stickerPack);
            }
        }
        HashSet hashSet = this.A04;
        hashSet.clear();
        hashSet.addAll(list);
        AbstractC17590kg.A00(this, 822042078);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i, View view, ViewGroup viewGroup) {
        M2P m2p;
        if (view instanceof M2P) {
            m2p = (M2P) view;
            if (!m2p.A0I) {
                Context context = this.A00;
                m2p = new M2P(context);
                m2p.A0G = Absent.INSTANCE;
                m2p.A0D = (C49022NfC) C272118f.A01(100964);
                m2p.setContentView(C01932._name_removed__res_0x7f1e05b9);
                m2p.A0C = (C49Y) AbstractC93734aB.A12(context);
                m2p.A0F = (C143356mz) C272118f.A01(131275);
                m2p.A0I = true;
                m2p.A07 = (ImageView) AbstractC07540Bh.A02(m2p, R.id._name_removed__res_0x7f0b16ef);
                m2p.A08 = (ProgressBar) AbstractC07540Bh.A02(m2p, R.id._name_removed__res_0x7f0b1226);
                m2p.A0A = ECG.A08(m2p, R.id._name_removed__res_0x7f0b0f3b);
                m2p.A09 = ECG.A08(m2p, R.id._name_removed__res_0x7f0b0151);
                m2p.A06 = (ImageView) AbstractC07540Bh.A02(m2p, R.id._name_removed__res_0x7f0b1545);
                m2p.A04 = AbstractC07540Bh.A02(m2p, R.id._name_removed__res_0x7f0b1554);
                ImageView imageView = (ImageView) AbstractC07540Bh.A02(m2p, R.id._name_removed__res_0x7f0b096e);
                m2p.A05 = imageView;
                ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(m2p.getContext(), R.attr._name_removed__res_0x7f040cb6, C01942._name_removed__res_0x7f1f050a);
                m2p.A03 = contextThemeWrapperA06;
                C1Dq c1Dq = new C1Dq((C4DX) m2p.A0C);
                c1Dq.A05(m2p, "com.facebook.orca.stickers.DOWNLOAD_PROGRESS");
                c1Dq.A05(m2p, "com.facebook.orca.stickers.DOWNLOAD_SUCCESS");
                m2p.A0B = AbstractC93734aB.A0N(c1Dq, m2p, "com.facebook.orca.stickers.DOWNLOAD_FAILURE");
                m2p.A00 = C0DE.A03(contextThemeWrapperA06, R.attr._name_removed__res_0x7f040caa, C01903.orca_stickers_store_pack_delete);
                m2p.A01 = C0DE.A03(contextThemeWrapperA06, R.attr._name_removed__res_0x7f040cac, C01903.orca_stickers_store_pack_download);
                m2p.A02 = C0DE.A03(contextThemeWrapperA06, R.attr._name_removed__res_0x7f040cad, C01892.orca_stickers_store_pack_downloaded);
                C0AH.A0B(imageView, new C37404Hpw(context, m2p));
                C2KC.A01(imageView, C0RG.A01);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        StickerPack stickerPack = (StickerPack) getItem(i);
        LinkedHashMap linkedHashMap = this.A05;
        Preconditions.checkNotNull(stickerPack);
        boolean zContainsKey = linkedHashMap.containsKey(stickerPack.A0B);
        boolean z = this.A06;
        EnumC147146tj enumC147146tj = this.A02;
        m2p.A0H = stickerPack.A0B;
        m2p.A0E = stickerPack;
        m2p.A0J = zContainsKey;
        m2p.A0K = z;
        m2p.A0I = true;
        m2p.A0G = Optional.m407of(enumC147146tj);
        m2p.A01();
        m2p.A04.setOnClickListener(new ViewOnClickListenerC48799NbC(2, this, stickerPack, zContainsKey));
        m2p.A06.setOnClickListener(new ViewOnClickListenerC48817NbU(20, stickerPack, this, m2p));
        return m2p;
    }
}
