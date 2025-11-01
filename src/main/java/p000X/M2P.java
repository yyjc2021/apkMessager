package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.stickers.model.StickerPack;
import com.google.common.base.Objects;
import com.google.common.base.Optional;

/* loaded from: classes9.dex */
public final class M2P extends HTS implements InterfaceC09450Kv, CallerContextable {
    public static final CallerContext A0L = CallerContext.A08(M2P.class, "sticker_store");
    public static final String __redex_internal_original_name = "StickerStoreListItemView";
    public int A00;
    public int A01;
    public int A02;
    public Context A03;
    public View A04;
    public ImageView A05;
    public ImageView A06;
    public ImageView A07;
    public ProgressBar A08;
    public TextView A09;
    public TextView A0A;
    public C4EB A0B;
    public C49Y A0C;
    public C49022NfC A0D;
    public StickerPack A0E;
    public C143356mz A0F;
    public Optional A0G;
    public String A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    private void A00() {
        ImageView imageView;
        Object[] objArr;
        Resources resources;
        int i;
        C49022NfC c49022NfC = this.A0D;
        boolean zA02 = c49022NfC.A02(this.A0E);
        if (c49022NfC.A02(this.A0E)) {
            imageView = this.A06;
            imageView.setImageResource(this.A01);
            objArr = new Object[2];
            resources = getResources();
            i = 2132033481;
        } else {
            boolean z = this.A0J;
            imageView = this.A06;
            if (z) {
                imageView.setImageResource(this.A02);
                objArr = new Object[2];
                resources = getResources();
                i = 2132033480;
            } else {
                imageView.setImageResource(this.A01);
                objArr = new Object[2];
                resources = getResources();
                i = 2132033479;
            }
        }
        objArr[0] = resources.getString(i);
        objArr[1] = this.A0E.A0C;
        String strA00 = StringLocaleUtil.A00("%s %s", objArr);
        if (this.A0E.A0J) {
            imageView.setEnabled(false);
        } else {
            imageView.setEnabled(!zA02);
        }
        imageView.setVisibility(0);
        imageView.setContentDescription(strA00);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void A01() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.M2P.A01():void");
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(-684711616);
        StickerPack stickerPack = (StickerPack) intent.getParcelableExtra("stickerPack");
        if (this.A0K || stickerPack == null || !Objects.equal(this.A0H, stickerPack.A0B)) {
            i = -1403630;
        } else {
            A00();
            if (AnonymousClass001.A1W("com.facebook.orca.stickers.DOWNLOAD_PROGRESS", intent)) {
                this.A08.setProgress(intent.getIntExtra("progress", 0));
            }
            i = 1155897683;
        }
        C0D8.A01(i, iA00);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(518947258);
        super.onAttachedToWindow();
        this.A0B.Cm1();
        C0DX.A0C(-1102517329, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1466304401);
        this.A0B.DGl();
        super.onDetachedFromWindow();
        C0DX.A0C(-1672553451, iA06);
    }
}
