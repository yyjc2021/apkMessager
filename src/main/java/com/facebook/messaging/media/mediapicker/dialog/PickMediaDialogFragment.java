package com.facebook.messaging.media.mediapicker.dialog;

import android.R;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.camerautil.CropImage;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.AbstractC105624xc;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass469;
import p000X.C06I;
import p000X.C0DX;
import p000X.C0MD;
import p000X.C0NH;
import p000X.C133746Pz;
import p000X.C183888l0;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CI;
import p000X.C1E6;
import p000X.C272118f;
import p000X.C48025MsI;
import p000X.C4IA;
import p000X.C51p;
import p000X.C5VN;
import p000X.C5VO;
import p000X.C5VS;
import p000X.C5VT;
import p000X.C5VY;
import p000X.C5VZ;
import p000X.ECF;
import p000X.ECH;
import p000X.ECJ;
import p000X.EDM;
import p000X.EDO;
import p000X.FDO;
import p000X.FKM;
import p000X.HQ3;
import p000X.InterfaceC165107nL;
import p000X.L9S;
import p000X.MDo;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class PickMediaDialogFragment extends AbstractC48312Ay {
    public ContentResolver A00;
    public Uri A01;
    public Uri A02;
    public Bundle A03;
    public FbUserSession A04;
    public C0NH A05;
    public C1CI A06;
    public L9S A07;
    public HQ3 A08;
    public PickMediaDialogParams A09;
    public C06I A0A;
    public C5VN A0B;
    public C133746Pz A0C;
    public ListenableFuture A0D;
    public AnonymousClass469 A0E;
    public Executor A0F;
    public C48025MsI A0G;
    public C183888l0 A0H;

    public static PickMediaDialogFragment A06(PickMediaDialogParams pickMediaDialogParams) {
        if (pickMediaDialogParams.A01 == FKM.A02) {
            ImmutableSet immutableSet = pickMediaDialogParams.A02;
            AnonymousClass066.A04(C18O.A1U(immutableSet.size(), 1));
            AnonymousClass066.A04(immutableSet.contains(C5VO.A0G));
        }
        if (pickMediaDialogParams.A00 != null) {
            ImmutableSet immutableSet2 = pickMediaDialogParams.A02;
            AnonymousClass066.A04(immutableSet2.size() == 1);
            AnonymousClass066.A04(immutableSet2.contains(C5VO.A0G));
            AnonymousClass066.A04(!pickMediaDialogParams.A04);
        }
        PickMediaDialogFragment pickMediaDialogFragment = new PickMediaDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(MDo.__redex_internal_original_name, pickMediaDialogParams);
        pickMediaDialogFragment.setArguments(bundleA0G);
        return pickMediaDialogFragment;
    }

    public static void A08(PickMediaDialogFragment pickMediaDialogFragment) {
        if (pickMediaDialogFragment.isAdded()) {
            HQ3 hq3 = pickMediaDialogFragment.A08;
            if (hq3 != null) {
                hq3.BtK();
            }
            pickMediaDialogFragment.A10();
        }
    }

    public static void A09(PickMediaDialogFragment pickMediaDialogFragment) {
        if (pickMediaDialogFragment.isAdded()) {
            HQ3 hq3 = pickMediaDialogFragment.A08;
            if (hq3 != null) {
                hq3.onError();
            }
            pickMediaDialogFragment.A10();
        }
    }

    private void A0A(List list) {
        C1E6.A0E(EDM.A00(this, 35), EDO.A00(this.A0E, this, list, 5), this.A0F);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setCanceledOnTouchOutside(true);
        return dialogA0y;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1437206651);
        super.onActivityCreated(bundle);
        this.A03 = bundle;
        InterfaceC165107nL interfaceC165107nLA01 = ((C51p) AbstractC272018e.A05(49243)).A01(this);
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(AbstractC105624xc.A00));
        if (this.A09.A01 == FKM.A02) {
            arrayListA0v.add("android.permission.CAMERA");
        }
        String[] strArrA1b = AnonymousClass001.A1b(arrayListA0v);
        FDO fdo = new FDO();
        fdo.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC165107nLA01.AHf(fdo, strArrA1b);
        C0DX.A08(2087297159, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0058  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        ImmutableList immutableListM411of;
        MediaResource mediaResourceA0r;
        Uri uri;
        C5VS c5vsA00;
        C5VT c5vt;
        C5VY c5vy;
        C5VZ c5vz;
        if (i == 1) {
            if (i2 == -1) {
                if (intent.getClipData() != null) {
                    ClipData clipData = intent.getClipData();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                        builder.add((Object) clipData.getItemAt(i3).getUri());
                    }
                    immutableListM411of = builder.build();
                } else {
                    immutableListM411of = ImmutableList.m411of((Object) intent.getData());
                }
                Uri uri2 = (Uri) immutableListM411of.get(0);
                try {
                    C0MD c0md = new C0MD();
                    c0md.A0B(requireActivity(), uri2);
                    Uri uriFromFile = Uri.fromFile(c0md.A0A());
                    String type = this.A00.getType(uriFromFile);
                    if (type == null && (type = intent.getType()) == null) {
                        type = URLConnection.guessContentTypeFromName(uriFromFile.getPath());
                    }
                    C5VS c5vsA002 = C5VS.A00();
                    c5vsA002.A03(uriFromFile);
                    c5vsA002.A06(C5VT.A0B);
                    c5vsA002.A0Z = new MediaResourceSendSource(C5VY.A0Q, C5VZ.A07);
                    if (type == null || !type.contains("image")) {
                        this.A05.DBI(AbstractC22351AkC.A00(377), "unsupported/unknown media type returned from gallery");
                    } else {
                        c5vsA002.A02();
                        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA002);
                        if (C183888l0.A00(mediaResourceA0p)) {
                            ImmutableList immutableListA14 = ECF.A14(ImmutableList.builder(), mediaResourceA0p);
                            if (this.A09.A00 == null) {
                                A0A(immutableListA14);
                                return;
                            } else {
                                mediaResourceA0r = AbstractC93734aB.A0r(immutableListA14, 0);
                                uri = mediaResourceA0r.A0G;
                            }
                        }
                    }
                    A09(this);
                    return;
                } catch (SecurityException unused) {
                    A08(this);
                    return;
                }
            }
            A08(this);
            return;
        }
        if (i == 2) {
            if (i2 == -1) {
                if (this.A09.A00 == null) {
                    c5vsA00 = C5VS.A00();
                    c5vsA00.A03(this.A01);
                    c5vsA00.A02();
                    c5vsA00.A06(C5VT.A05);
                    c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A0k, C5VZ.A02);
                    A0A(ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vsA00)));
                    return;
                }
                uri = this.A01;
            }
            A08(this);
            return;
        }
        if (i == 3) {
            MediaResourceSendSource mediaResourceSendSource = MediaResourceSendSource.A03;
            FKM fkm = this.A09.A01;
            int iOrdinal = fkm.ordinal();
            if (iOrdinal == 1) {
                c5vt = C5VT.A05;
                c5vy = C5VY.A0k;
                c5vz = C5VZ.A02;
            } else if (iOrdinal != 0) {
                c5vt = C5VT.A0S;
                if (fkm == FKM.A03) {
                    c5vt = C5VT.A0B;
                }
                if (i2 == -1) {
                    c5vsA00 = C5VS.A00();
                    c5vsA00.A03(this.A02);
                    c5vsA00.A02();
                    c5vsA00.A0P = c5vt;
                    c5vsA00.A09(mediaResourceSendSource);
                    A0A(ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vsA00)));
                    return;
                }
            } else {
                c5vt = C5VT.A0B;
                c5vy = C5VY.A0Q;
                c5vz = C5VZ.A07;
            }
            mediaResourceSendSource = new MediaResourceSendSource(c5vy, c5vz);
            if (fkm == FKM.A03) {
            }
            if (i2 == -1) {
            }
        } else {
            if (i != 5) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            if (i2 == -1) {
                List parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_media_items");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = C4IA.A01((Message) intent.getExtras().getParcelable("message"));
                }
                if (this.A09.A00 == null) {
                    A0A(parcelableArrayListExtra);
                    return;
                } else {
                    mediaResourceA0r = (MediaResource) C18N.A0p(parcelableArrayListExtra);
                    uri = mediaResourceA0r.A0G;
                }
            }
        }
        A08(this);
        return;
        CropImageParams cropImageParams = this.A09.A00;
        Intent intentA0E = C18N.A0E(getContext(), CropImage.class);
        intentA0E.setDataAndType(uri, "image/*");
        intentA0E.putExtra("outputX", cropImageParams.A02);
        intentA0E.putExtra("outputY", cropImageParams.A03);
        intentA0E.putExtra("aspectX", cropImageParams.A00);
        intentA0E.putExtra("aspectY", cropImageParams.A01);
        intentA0E.putExtra("defaultCropSizeShouldFitImage", cropImageParams.A04);
        intentA0E.putExtra("scale", true);
        intentA0E.putExtra("output", this.A02);
        intentA0E.putExtra(C18M.A00(227), Bitmap.CompressFormat.JPEG.toString());
        this.A0A.A06().A0D(intentA0E, this, 3);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(646940118);
        super.onCreate(bundle);
        this.A04 = ECJ.A09(this);
        this.A00 = (ContentResolver) AbstractC22356AkH.A0l(this, 131205);
        this.A05 = C18O.A0D();
        this.A0B = (C5VN) C272118f.A01(49287);
        this.A0H = (C183888l0) C272118f.A01(66715);
        this.A0G = (C48025MsI) C272118f.A01(101123);
        this.A07 = (L9S) C272118f.A01(131280);
        this.A0A = (C06I) C272118f.A01(3);
        this.A0C = (C133746Pz) AbstractC22356AkH.A0l(this, 49494);
        this.A0E = (AnonymousClass469) C272118f.A01(16397);
        this.A0F = ECH.A17();
        this.A06 = (C1CI) C272118f.A01(16424);
        A0q(2, R.style.Theme.Translucent.NoTitleBar);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A09 = (PickMediaDialogParams) bundle2.getParcelable(MDo.__redex_internal_original_name);
        }
        if (bundle != null) {
            this.A01 = (Uri) bundle.getParcelable("tmp_camera_file");
            this.A02 = (Uri) bundle.getParcelable("tmp_crop_file");
        }
        C0DX.A08(-232539447, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(405032069);
        super.onDestroy();
        AbstractC22356AkH.A1W(this.A0D);
        this.A08 = null;
        C0DX.A08(-522668769, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("tmp_camera_file", this.A01);
        bundle.putParcelable("tmp_crop_file", this.A02);
    }
}
