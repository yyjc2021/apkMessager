package com.facebook.messaging.camerautil;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.StatFs;
import android.provider.MediaStore;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22355AkG;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RC;
import p000X.C18M;
import p000X.C41553JjV;
import p000X.C41783JnT;
import p000X.C42002Jta;
import p000X.ECE;
import p000X.ECH;
import p000X.EnumC39765IuY;
import p000X.IYD;
import p000X.InterfaceC44553KyZ;
import p000X.InterfaceC44572Kys;
import p000X.K09;
import p000X.KBJ;
import p000X.KBK;
import p000X.KBL;
import p000X.KBM;
import p000X.KBN;
import p000X.KRN;
import p000X.RunnableC43113KYj;
import p000X.RunnableC43114KYk;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class CropImage extends FbFragmentActivity {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public ContentResolver A04;
    public Bitmap.CompressFormat A05;
    public Bitmap A06;
    public Uri A07;
    public CropImageView A08;
    public C41783JnT A09;
    public InterfaceC44572Kys A0A;
    public Runnable A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public InterfaceC44553KyZ A0G;
    public final Handler A0H;
    public final ArrayList A0I;

    public CropImage(int i) {
        this.A0I = AnonymousClass001.A0t();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        InterfaceC44553KyZ interfaceC44553KyZ = this.A0G;
        if (interfaceC44553KyZ != null) {
            interfaceC44553KyZ.close();
        }
        super.A2n();
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            RunnableC43113KYj runnableC43113KYj = (RunnableC43113KYj) it.next();
            Runnable runnable = runnableC43113KYj.A03;
            runnable.run();
            runnableC43113KYj.A00.removeCallbacks(runnable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0070, code lost:
    
        if (r2 < 1) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0276  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        EnumC39765IuY enumC39765IuY;
        int i;
        ImageManager$ImageListParam imageManager$ImageListParam;
        InterfaceC44553KyZ kbl;
        InterfaceC44572Kys interfaceC44572KysAsO;
        String string;
        int i2;
        super.A31(bundle);
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            it.next();
        }
        this.A04 = getContentResolver();
        requestWindowFeature(1);
        setContentView(C01932._name_removed__res_0x7f1e0580);
        this.A08 = (CropImageView) findViewById(R.id._name_removed__res_0x7f0b0a1d);
        try {
            Uri uri = C41553JjV.A00;
            if ("mounted".equals(Environment.getExternalStorageState())) {
                synchronized (C0RC.class) {
                }
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().toString());
                int availableBlocks = (int) ((statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1500000.0f);
                if (availableBlocks != -1) {
                }
            }
            i2 = 2132019673;
            if (Environment.getExternalStorageState() == "checking") {
                i2 = 2132019676;
            }
        } catch (Exception unused) {
        }
        String string2 = getString(i2);
        if (string2 != null) {
            AbstractC165607oQ.A1G(this, string2, 5000);
        }
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Uri uri2 = (Uri) extras.getParcelable("output");
            this.A07 = uri2;
            if (uri2 != null && (string = extras.getString(C18M.A00(227))) != null) {
                this.A05 = Bitmap.CompressFormat.valueOf(string);
            }
            this.A00 = extras.getInt("aspectX");
            this.A01 = extras.getInt("aspectY");
            this.A02 = extras.getInt("outputX");
            this.A03 = extras.getInt("outputY");
            this.A0C = extras.getBoolean(ECE.A00(482), false);
            this.A0E = extras.getBoolean("scale", true);
        }
        Uri data = intent.getData();
        ContentResolver contentResolver = this.A04;
        String string3 = data == null ? data.toString() : "";
        String queryParameter = null;
        if (!string3.startsWith("content://drm")) {
            enumC39765IuY = EnumC39765IuY.ALL;
            i = 2;
        } else if (string3.startsWith("content://media/external/video")) {
            enumC39765IuY = EnumC39765IuY.EXTERNAL;
            i = 4;
        } else {
            if (!string3.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) && !string3.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) {
                imageManager$ImageListParam = new ImageManager$ImageListParam();
                imageManager$ImageListParam.A02 = data;
                EnumC39765IuY enumC39765IuY2 = imageManager$ImageListParam.A03;
                int i3 = imageManager$ImageListParam.A00;
                int i4 = imageManager$ImageListParam.A01;
                String str = imageManager$ImageListParam.A04;
                Uri uri3 = imageManager$ImageListParam.A02;
                if (imageManager$ImageListParam.A05 || contentResolver == null) {
                    kbl = new KBL();
                } else if (uri3 != null) {
                    KBK kbk = new KBK();
                    kbk.A00 = uri3;
                    KBJ kbj = new KBJ();
                    kbj.A02 = kbk;
                    kbj.A00 = contentResolver;
                    kbj.A01 = uri3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kbk.A01 = kbj;
                    kbl = kbk;
                } else {
                    String externalStorageState = Environment.getExternalStorageState();
                    if (!"mounted".equals(externalStorageState)) {
                        boolean z = "mounted_ro".equals(externalStorageState);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        if (z && enumC39765IuY2 != EnumC39765IuY.INTERNAL && (i3 & 1) != 0) {
                            arrayListA0t.add(new IYD(contentResolver, C41553JjV.A00, C41553JjV.A01, str, i4));
                        }
                        if ((enumC39765IuY2 == EnumC39765IuY.INTERNAL || enumC39765IuY2 == EnumC39765IuY.ALL) && (i3 & 1) != 0) {
                            arrayListA0t.add(new IYD(contentResolver, MediaStore.Images.Media.INTERNAL_CONTENT_URI, MediaStore.Images.Thumbnails.INTERNAL_CONTENT_URI, str, i4));
                        }
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            KBN kbn = (KBN) it2.next();
                            if (kbn.getCount() == 0) {
                                kbn.close();
                                it2.remove();
                            }
                        }
                        kbl = arrayListA0t.size() == 1 ? (KBN) arrayListA0t.get(0) : new KBM((InterfaceC44553KyZ[]) arrayListA0t.toArray(new InterfaceC44553KyZ[arrayListA0t.size()]), i4);
                    }
                }
                this.A0G = kbl;
                interfaceC44572KysAsO = kbl.AsO(data);
                this.A0A = interfaceC44572KysAsO;
                if (interfaceC44572KysAsO != null) {
                    this.A06 = interfaceC44572KysAsO.DEv();
                }
                if (this.A06 == null) {
                    finish();
                    return;
                }
                Window window = getWindow();
                Preconditions.checkNotNull(window);
                window.addFlags(1024);
                MigColorScheme migColorSchemeA0V = ECH.A0V(this);
                View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b06d8);
                Preconditions.checkNotNull(viewFindViewById);
                TextView textView = (TextView) viewFindViewById;
                K09.A01(textView, this, 47);
                AbstractC165617oR.A11(textView, migColorSchemeA0V.B7L());
                AbstractC22355AkG.A16(textView, migColorSchemeA0V);
                View viewFindViewById2 = findViewById(R.id._name_removed__res_0x7f0b1385);
                Preconditions.checkNotNull(viewFindViewById2);
                TextView textView2 = (TextView) viewFindViewById2;
                K09.A01(textView2, this, 48);
                AbstractC165617oR.A11(textView2, migColorSchemeA0V.B7L());
                AbstractC22355AkG.A16(textView2, migColorSchemeA0V);
                if (isFinishing()) {
                    return;
                }
                this.A08.setImageBitmap(this.A06);
                C42002Jta.A02(this.A0H, this, new KRN(this), getResources().getString(2132023695));
                return;
            }
            Preconditions.checkNotNull(data);
            queryParameter = data.getQueryParameter("bucketId");
            enumC39765IuY = EnumC39765IuY.ALL;
            i = 1;
        }
        imageManager$ImageListParam = new ImageManager$ImageListParam();
        imageManager$ImageListParam.A03 = enumC39765IuY;
        imageManager$ImageListParam.A00 = i;
        imageManager$ImageListParam.A01 = 1;
        imageManager$ImageListParam.A04 = queryParameter;
        EnumC39765IuY enumC39765IuY22 = imageManager$ImageListParam.A03;
        int i32 = imageManager$ImageListParam.A00;
        int i42 = imageManager$ImageListParam.A01;
        String str2 = imageManager$ImageListParam.A04;
        Uri uri32 = imageManager$ImageListParam.A02;
        if (imageManager$ImageListParam.A05) {
            kbl = new KBL();
        }
        this.A0G = kbl;
        interfaceC44572KysAsO = kbl.AsO(data);
        this.A0A = interfaceC44572KysAsO;
        if (interfaceC44572KysAsO != null) {
        }
        if (this.A06 == null) {
        }
        i2 = 2132019674;
        String string22 = getString(i2);
        if (string22 != null) {
        }
        Intent intent2 = getIntent();
        Bundle extras2 = intent2.getExtras();
        if (extras2 != null) {
        }
        Uri data2 = intent2.getData();
        ContentResolver contentResolver2 = this.A04;
        if (data2 == null) {
        }
        String queryParameter2 = null;
        if (!string3.startsWith("content://drm")) {
        }
        imageManager$ImageListParam = new ImageManager$ImageListParam();
        imageManager$ImageListParam.A03 = enumC39765IuY;
        imageManager$ImageListParam.A00 = i;
        imageManager$ImageListParam.A01 = 1;
        imageManager$ImageListParam.A04 = queryParameter2;
        EnumC39765IuY enumC39765IuY222 = imageManager$ImageListParam.A03;
        int i322 = imageManager$ImageListParam.A00;
        int i422 = imageManager$ImageListParam.A01;
        String str22 = imageManager$ImageListParam.A04;
        Uri uri322 = imageManager$ImageListParam.A02;
        if (imageManager$ImageListParam.A05) {
        }
        this.A0G = kbl;
        interfaceC44572KysAsO = kbl.AsO(data2);
        this.A0A = interfaceC44572KysAsO;
        if (interfaceC44572KysAsO != null) {
        }
        if (this.A06 == null) {
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-4327033);
        super.onPause();
        C0DX.A07(-940164817, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-1465999626);
        super.onStart();
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            ((RunnableC43113KYj) it.next()).A01.show();
        }
        C0DX.A07(1329181583, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(1900099081);
        super.onStop();
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            ((RunnableC43113KYj) it.next()).A01.hide();
        }
        C0DX.A07(-1780557961, iA00);
    }

    public CropImage() {
        this(0);
        this.A05 = Bitmap.CompressFormat.JPEG;
        this.A07 = null;
        this.A0H = new Handler();
        this.A0C = false;
        this.A0B = new RunnableC43114KYk(this);
    }
}
