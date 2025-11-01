package p000X;

import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.location.Location;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.WorkSource;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.fido2.api.common.UserVerificationRequirement;
import com.google.android.gms.fido.fido2.api.common.UvmEntries;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;
import com.google.android.gms.fido.fido2.api.common.zzab;
import com.google.android.gms.fido.fido2.api.common.zzad;
import com.google.android.gms.fido.fido2.api.common.zzag;
import com.google.android.gms.fido.fido2.api.common.zzai;
import com.google.android.gms.fido.fido2.api.common.zzak;
import com.google.android.gms.fido.fido2.api.common.zzaw;
import com.google.android.gms.fido.fido2.api.common.zzf;
import com.google.android.gms.fido.fido2.api.common.zzh;
import com.google.android.gms.fido.fido2.api.common.zzq;
import com.google.android.gms.fido.fido2.api.common.zzs;
import com.google.android.gms.fido.fido2.api.common.zzu;
import com.google.android.gms.fido.fido2.api.common.zzz;
import com.google.android.gms.internal.auth.zzbv;
import com.google.android.gms.internal.gtm.zzbk;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzee;
import com.google.android.gms.internal.location.zzeg;
import com.google.android.gms.internal.location.zzei;
import com.google.android.gms.internal.location.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzn;
import com.google.android.gms.internal.mlkit_vision_text_common.zznl;
import com.google.android.gms.internal.mlkit_vision_text_common.zznr;
import com.google.android.gms.internal.mlkit_vision_text_common.zznt;
import com.google.android.gms.internal.mlkit_vision_text_common.zznv;
import com.google.android.gms.internal.mlkit_vision_text_common.zznx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzp;
import com.google.android.gms.internal.mlkit_vision_text_common.zzr;
import com.google.android.gms.internal.vision.zzk;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.safetynet.HarmfulAppsData;
import com.google.android.gms.safetynet.SafeBrowsingData;
import com.google.android.gms.safetynet.zza;
import com.google.android.gms.signin.internal.zaa;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wearable.internal.zzas;
import com.google.android.gms.wearable.internal.zzb;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.gms.wearable.internal.zzbu;
import com.google.android.gms.wearable.internal.zzcj;
import com.google.android.gms.wearable.internal.zzcl;
import com.google.android.gms.wearable.internal.zzgp;
import com.google.android.gms.wearable.internal.zzhf;
import com.google.android.gms.wearable.internal.zzhg;
import com.google.android.gms.wearable.internal.zzhu;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.Month;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.play.core.review.ReviewInfo;
import com.google.common.collect.ImmutableList;
import com.google.firebase.iid.zzm;
import com.instagram.common.clips.model.ClipSegment;
import com.instagram.common.clips.model.ClipsCropKeyframe;
import com.instagram.common.clips.model.ClipsMask;
import com.instagram.common.clips.model.ClipsMaskKeyframe;
import com.instagram.common.clips.model.ClipsOpacityKeyframe;
import com.instagram.common.clips.model.ClipsTransformKeyframe;
import com.instagram.common.clips.model.ColorAdjustments;
import com.instagram.common.clips.model.CropTransform;
import com.instagram.common.clips.model.HSLColorAdjustments;
import com.instagram.common.clips.model.LayoutTransform;
import com.instagram.common.clips.model.RetouchFilterParams;
import com.instagram.common.clips.model.SubjectEffectData;
import com.instagram.common.clips.model.VoiceEnhanceParams;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NRw implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2814$t;

    public NRw(int i) {
        this.f2814$t = i;
    }

    public static float A00(Parcel parcel, int i) {
        C2HF.A0A(parcel, i);
        return parcel.readFloat();
    }

    public static NRw A01(int i) {
        return new NRw(i);
    }

    public static Integer A02(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return Integer.valueOf(parcel.readInt());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2620:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:3524:0x1c1d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:3545:0x1c65 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.firebase.iid.zzm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v10, types: [com.google.android.material.datepicker.SingleDateSelector, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v104, types: [com.google.android.gms.fido.fido2.api.common.UserVerificationRequirement] */
    /* JADX WARN: Type inference failed for: r15v106 */
    /* JADX WARN: Type inference failed for: r15v108 */
    /* JADX WARN: Type inference failed for: r15v109 */
    /* JADX WARN: Type inference failed for: r15v11, types: [com.google.android.material.datepicker.Month] */
    /* JADX WARN: Type inference failed for: r15v110 */
    /* JADX WARN: Type inference failed for: r15v111 */
    /* JADX WARN: Type inference failed for: r15v112 */
    /* JADX WARN: Type inference failed for: r15v113 */
    /* JADX WARN: Type inference failed for: r15v114 */
    /* JADX WARN: Type inference failed for: r15v115 */
    /* JADX WARN: Type inference failed for: r15v116 */
    /* JADX WARN: Type inference failed for: r15v117 */
    /* JADX WARN: Type inference failed for: r15v118 */
    /* JADX WARN: Type inference failed for: r15v119 */
    /* JADX WARN: Type inference failed for: r15v120 */
    /* JADX WARN: Type inference failed for: r15v121 */
    /* JADX WARN: Type inference failed for: r15v122 */
    /* JADX WARN: Type inference failed for: r15v123 */
    /* JADX WARN: Type inference failed for: r15v124 */
    /* JADX WARN: Type inference failed for: r15v125 */
    /* JADX WARN: Type inference failed for: r15v126 */
    /* JADX WARN: Type inference failed for: r15v127 */
    /* JADX WARN: Type inference failed for: r15v128 */
    /* JADX WARN: Type inference failed for: r15v129 */
    /* JADX WARN: Type inference failed for: r15v130 */
    /* JADX WARN: Type inference failed for: r15v131 */
    /* JADX WARN: Type inference failed for: r15v132 */
    /* JADX WARN: Type inference failed for: r15v133 */
    /* JADX WARN: Type inference failed for: r15v134 */
    /* JADX WARN: Type inference failed for: r15v135 */
    /* JADX WARN: Type inference failed for: r15v136 */
    /* JADX WARN: Type inference failed for: r15v137 */
    /* JADX WARN: Type inference failed for: r15v138 */
    /* JADX WARN: Type inference failed for: r15v139 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v140 */
    /* JADX WARN: Type inference failed for: r15v141 */
    /* JADX WARN: Type inference failed for: r15v142 */
    /* JADX WARN: Type inference failed for: r15v143 */
    /* JADX WARN: Type inference failed for: r15v144 */
    /* JADX WARN: Type inference failed for: r15v145 */
    /* JADX WARN: Type inference failed for: r15v146 */
    /* JADX WARN: Type inference failed for: r15v147 */
    /* JADX WARN: Type inference failed for: r15v148 */
    /* JADX WARN: Type inference failed for: r15v149 */
    /* JADX WARN: Type inference failed for: r15v150 */
    /* JADX WARN: Type inference failed for: r15v151 */
    /* JADX WARN: Type inference failed for: r15v152 */
    /* JADX WARN: Type inference failed for: r15v153 */
    /* JADX WARN: Type inference failed for: r15v154 */
    /* JADX WARN: Type inference failed for: r15v155 */
    /* JADX WARN: Type inference failed for: r15v156 */
    /* JADX WARN: Type inference failed for: r15v157 */
    /* JADX WARN: Type inference failed for: r15v158 */
    /* JADX WARN: Type inference failed for: r15v159 */
    /* JADX WARN: Type inference failed for: r15v16, types: [com.google.android.material.datepicker.CalendarConstraints] */
    /* JADX WARN: Type inference failed for: r15v160 */
    /* JADX WARN: Type inference failed for: r15v161 */
    /* JADX WARN: Type inference failed for: r15v162 */
    /* JADX WARN: Type inference failed for: r15v163 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.instagram.common.clips.model.ColorAdjustments] */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.instagram.common.clips.model.ClipsTransformKeyframe] */
    /* JADX WARN: Type inference failed for: r15v31, types: [com.google.android.gms.vision.face.internal.client.LandmarkParcel] */
    /* JADX WARN: Type inference failed for: r15v35, types: [com.google.android.gms.vision.barcode.Barcode$UrlBookmark, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v36, types: [com.google.android.gms.vision.barcode.Barcode$WiFi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v37, types: [com.google.android.gms.vision.barcode.Barcode$Phone, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v38, types: [com.google.android.gms.vision.barcode.Barcode$Sms, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v39, types: [com.google.android.gms.vision.barcode.Barcode$GeoPoint, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4, types: [com.instagram.common.clips.model.ClipsOpacityKeyframe] */
    /* JADX WARN: Type inference failed for: r15v40, types: [com.google.android.gms.vision.barcode.Barcode$PersonName, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v42, types: [com.google.android.gms.vision.barcode.Barcode$DriverLicense, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v43, types: [com.google.android.gms.vision.barcode.Barcode$Email, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v44, types: [com.google.android.gms.vision.barcode.Barcode$CalendarEvent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v45, types: [com.google.android.gms.vision.barcode.Barcode$ContactInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v46, types: [com.google.android.gms.vision.barcode.Barcode$CalendarDateTime, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v48, types: [com.google.android.gms.vision.barcode.Barcode, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v49, types: [com.google.android.gms.vision.barcode.Barcode$Address, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v5, types: [com.instagram.common.clips.model.ClipsMaskKeyframe] */
    /* JADX WARN: Type inference failed for: r15v54, types: [com.google.android.gms.safetynet.SafeBrowsingData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v6, types: [com.instagram.common.clips.model.ClipsMask] */
    /* JADX WARN: Type inference failed for: r15v62, types: [com.google.android.gms.location.LocationSettingsRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v64, types: [com.google.android.gms.location.LocationRequest] */
    /* JADX WARN: Type inference failed for: r15v66, types: [com.google.android.gms.internal.vision.zzs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v67, types: [com.google.android.gms.internal.vision.zzk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v70, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v78, types: [com.google.android.gms.internal.mlkit_vision_text_common.zzd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v8, types: [com.instagram.common.clips.model.ClipSegment$VideoSegment] */
    /* JADX WARN: Type inference failed for: r15v81, types: [com.google.android.gms.internal.location.zzei] */
    /* JADX WARN: Type inference failed for: r15v82, types: [com.google.android.gms.internal.location.zzeg] */
    /* JADX WARN: Type inference failed for: r15v83, types: [com.google.android.gms.internal.location.zzee] */
    /* JADX WARN: Type inference failed for: r15v84, types: [com.google.android.gms.internal.gtm.zzbk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v86, types: [com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v87, types: [com.google.android.gms.fido.fido2.api.common.ErrorCode] */
    /* JADX WARN: Type inference failed for: r15v88, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v9, types: [com.instagram.common.clips.model.ClipSegment$PhotoSegment] */
    /* JADX WARN: Type inference failed for: r15v90, types: [com.google.android.gms.fido.fido2.api.common.zzq] */
    /* JADX WARN: Type inference failed for: r15v91, types: [com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier] */
    /* JADX WARN: Type inference failed for: r15v92, types: [com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria] */
    /* JADX WARN: Type inference failed for: r15v99, types: [com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) throws Throwable {
        Object zzmVar;
        Object[] array;
        int length;
        AbstractC46508MCa abstractC46508MCa;
        Throwable illegalArgumentException;
        switch (this.f2814$t) {
            case 0:
                int iA00 = C2HF.A00(parcel);
                boolean zA1V = false;
                while (parcel.dataPosition() < iA00) {
                    zA1V = AbstractC44815L6u.A1V(parcel, zA1V);
                }
                C2HF.A08(parcel, iA00);
                UserVerificationMethodExtension userVerificationMethodExtension = new UserVerificationMethodExtension();
                userVerificationMethodExtension.A00 = zA1V;
                zzmVar = userVerificationMethodExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return zzmVar;
            case 1:
                try {
                    zzmVar = UserVerificationRequirement.A00(parcel.readString());
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (C46686MLq e) {
                    illegalArgumentException = AnonymousClass001.A0U(e);
                    synchronized (AnonymousClass085.A00) {
                    }
                }
                break;
            case 2:
                int iA002 = C2HF.A00(parcel);
                ArrayList arrayListA07 = null;
                while (parcel.dataPosition() < iA002) {
                    int i = parcel.readInt();
                    if (((char) i) != 1) {
                        C2HF.A09(parcel, i);
                    } else {
                        arrayListA07 = C2HF.A07(parcel, UvmEntry.CREATOR, i);
                    }
                }
                C2HF.A08(parcel, iA002);
                UvmEntries uvmEntries = new UvmEntries();
                uvmEntries.A00 = arrayListA07;
                zzmVar = uvmEntries;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                int iA003 = C2HF.A00(parcel);
                int iA01 = 0;
                short sA01 = 0;
                short sA012 = 0;
                while (parcel.dataPosition() < iA003) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        iA01 = AbstractC44813L6s.A01(parcel, i2);
                    } else if (c == 2) {
                        sA01 = (short) AbstractC44813L6s.A01(parcel, i2);
                    } else if (c != 3) {
                        C2HF.A09(parcel, i2);
                    } else {
                        sA012 = (short) AbstractC44813L6s.A01(parcel, i2);
                    }
                }
                C2HF.A08(parcel, iA003);
                UvmEntry uvmEntry = new UvmEntry();
                uvmEntry.A00 = iA01;
                uvmEntry.A01 = sA01;
                uvmEntry.A02 = sA012;
                zzmVar = uvmEntry;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                int iA004 = C2HF.A00(parcel);
                UvmEntries uvmEntries2 = null;
                zzf zzfVar = null;
                AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs = null;
                zzh zzhVar = null;
                String strA0j = null;
                while (parcel.dataPosition() < iA004) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        uvmEntries2 = (UvmEntries) C2HF.A04(parcel, UvmEntries.CREATOR, i3);
                    } else if (c2 == 2) {
                        zzfVar = (zzf) C2HF.A04(parcel, zzf.CREATOR, i3);
                    } else if (c2 == 3) {
                        authenticationExtensionsCredPropsOutputs = (AuthenticationExtensionsCredPropsOutputs) C2HF.A04(parcel, AuthenticationExtensionsCredPropsOutputs.CREATOR, i3);
                    } else if (c2 != 4) {
                        strA0j = AbstractC44814L6t.A0j(parcel, strA0j, c2, 5, i3);
                    } else {
                        zzhVar = (zzh) C2HF.A04(parcel, zzh.CREATOR, i3);
                    }
                }
                C2HF.A08(parcel, iA004);
                AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = new AuthenticationExtensionsClientOutputs();
                authenticationExtensionsClientOutputs.A01 = uvmEntries2;
                authenticationExtensionsClientOutputs.A02 = zzfVar;
                authenticationExtensionsClientOutputs.A00 = authenticationExtensionsCredPropsOutputs;
                authenticationExtensionsClientOutputs.A03 = zzhVar;
                authenticationExtensionsClientOutputs.A04 = strA0j;
                zzmVar = authenticationExtensionsClientOutputs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                int iA005 = C2HF.A00(parcel);
                FidoAppIdExtension fidoAppIdExtension = null;
                zzs zzsVar = null;
                UserVerificationMethodExtension userVerificationMethodExtension2 = null;
                zzz zzzVar = null;
                zzab zzabVar = null;
                zzad zzadVar = null;
                zzu zzuVar = null;
                zzag zzagVar = null;
                GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = null;
                zzak zzakVar = null;
                zzaw zzawVar = null;
                zzai zzaiVar = null;
                while (parcel.dataPosition() < iA005) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 2:
                            fidoAppIdExtension = (FidoAppIdExtension) C2HF.A04(parcel, FidoAppIdExtension.CREATOR, i4);
                            break;
                        case 3:
                            zzsVar = (zzs) C2HF.A04(parcel, zzs.CREATOR, i4);
                            break;
                        case 4:
                            userVerificationMethodExtension2 = (UserVerificationMethodExtension) C2HF.A04(parcel, UserVerificationMethodExtension.CREATOR, i4);
                            break;
                        case 5:
                            zzzVar = (zzz) C2HF.A04(parcel, zzz.CREATOR, i4);
                            break;
                        case 6:
                            zzabVar = (zzab) C2HF.A04(parcel, zzab.CREATOR, i4);
                            break;
                        case 7:
                            zzadVar = (zzad) C2HF.A04(parcel, zzad.CREATOR, i4);
                            break;
                        case '\b':
                            zzuVar = (zzu) C2HF.A04(parcel, zzu.CREATOR, i4);
                            break;
                        case '\t':
                            zzagVar = (zzag) C2HF.A04(parcel, zzag.CREATOR, i4);
                            break;
                        case '\n':
                            googleThirdPartyPaymentExtension = (GoogleThirdPartyPaymentExtension) C2HF.A04(parcel, GoogleThirdPartyPaymentExtension.CREATOR, i4);
                            break;
                        case 11:
                            zzakVar = (zzak) C2HF.A04(parcel, zzak.CREATOR, i4);
                            break;
                        case '\f':
                            zzawVar = (zzaw) C2HF.A04(parcel, zzaw.CREATOR, i4);
                            break;
                        case '\r':
                            zzaiVar = (zzai) C2HF.A04(parcel, zzai.CREATOR, i4);
                            break;
                        default:
                            C2HF.A09(parcel, i4);
                            break;
                    }
                }
                C2HF.A08(parcel, iA005);
                zzmVar = new AuthenticationExtensions();
                zzmVar.A00 = fidoAppIdExtension;
                zzmVar.A02 = userVerificationMethodExtension2;
                zzmVar.A09 = zzsVar;
                zzmVar.A0B = zzzVar;
                zzmVar.A03 = zzabVar;
                zzmVar.A04 = zzadVar;
                zzmVar.A0A = zzuVar;
                zzmVar.A05 = zzagVar;
                zzmVar.A01 = googleThirdPartyPaymentExtension;
                zzmVar.A07 = zzakVar;
                zzmVar.A08 = zzawVar;
                zzmVar.A06 = zzaiVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                int iA006 = C2HF.A00(parcel);
                boolean zA1V2 = false;
                while (parcel.dataPosition() < iA006) {
                    zA1V2 = AbstractC44815L6u.A1V(parcel, zA1V2);
                }
                C2HF.A08(parcel, iA006);
                AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs2 = new AuthenticationExtensionsCredPropsOutputs();
                authenticationExtensionsCredPropsOutputs2.A00 = zA1V2;
                zzmVar = authenticationExtensionsCredPropsOutputs2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                int iA007 = C2HF.A00(parcel);
                byte[] bArrA0F = null;
                byte[] bArrA0F2 = null;
                while (parcel.dataPosition() < iA007) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 1) {
                        bArrA0F = C2HF.A0F(parcel, i5);
                    } else if (c3 != 2) {
                        C2HF.A09(parcel, i5);
                    } else {
                        bArrA0F2 = C2HF.A0F(parcel, i5);
                    }
                }
                C2HF.A08(parcel, iA007);
                PMQ pmqA01 = bArrA0F == null ? null : RKU.A01(bArrA0F, bArrA0F.length);
                PMQ pmqA012 = bArrA0F2 != null ? RKU.A01(bArrA0F2, bArrA0F2.length) : null;
                zzf zzfVar2 = new zzf();
                zzfVar2.A00 = pmqA01;
                zzfVar2.A01 = pmqA012;
                zzmVar = zzfVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                int iA008 = C2HF.A00(parcel);
                byte[] bArrA0F3 = null;
                boolean zA0E = false;
                while (parcel.dataPosition() < iA008) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        zA0E = C2HF.A0E(parcel, i6);
                    } else if (c4 != 2) {
                        C2HF.A09(parcel, i6);
                    } else {
                        bArrA0F3 = C2HF.A0F(parcel, i6);
                    }
                }
                C2HF.A08(parcel, iA008);
                PMQ pmqA013 = bArrA0F3 != null ? RKU.A01(bArrA0F3, bArrA0F3.length) : null;
                zzh zzhVar2 = new zzh();
                zzhVar2.A01 = zA0E;
                zzhVar2.A00 = pmqA013;
                zzmVar = zzhVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                int iA009 = C2HF.A00(parcel);
                byte[] bArrA0F4 = null;
                byte[] bArrA0F5 = null;
                byte[] bArrA0F6 = null;
                byte[] bArrA0F7 = null;
                byte[] bArrA0F8 = null;
                while (parcel.dataPosition() < iA009) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 2) {
                        bArrA0F4 = C2HF.A0F(parcel, i7);
                    } else if (c5 == 3) {
                        bArrA0F5 = C2HF.A0F(parcel, i7);
                    } else if (c5 == 4) {
                        bArrA0F6 = C2HF.A0F(parcel, i7);
                    } else if (c5 == 5) {
                        bArrA0F7 = C2HF.A0F(parcel, i7);
                    } else if (c5 != 6) {
                        C2HF.A09(parcel, i7);
                    } else {
                        bArrA0F8 = C2HF.A0F(parcel, i7);
                    }
                }
                C2HF.A08(parcel, iA009);
                PMQ pmqA0f = AbstractC44814L6t.A0f(bArrA0F4);
                PMQ pmqA0f2 = AbstractC44814L6t.A0f(bArrA0F5);
                PMQ pmqA0f3 = AbstractC44814L6t.A0f(bArrA0F6);
                PMQ pmqA0f4 = AbstractC44814L6t.A0f(bArrA0F7);
                PMQ pmqA014 = bArrA0F8 == null ? null : RKU.A01(bArrA0F8, bArrA0F8.length);
                AuthenticatorAssertionResponse authenticatorAssertionResponse = new AuthenticatorAssertionResponse();
                C1ZW.A02(pmqA0f);
                authenticatorAssertionResponse.A00 = pmqA0f;
                C1ZW.A02(pmqA0f2);
                authenticatorAssertionResponse.A01 = pmqA0f2;
                C1ZW.A02(pmqA0f3);
                authenticatorAssertionResponse.A02 = pmqA0f3;
                C1ZW.A02(pmqA0f4);
                authenticatorAssertionResponse.A03 = pmqA0f4;
                authenticatorAssertionResponse.A04 = pmqA014;
                zzmVar = authenticatorAssertionResponse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                int iA0010 = C2HF.A00(parcel);
                byte[] bArrA0F9 = null;
                byte[] bArrA0F10 = null;
                byte[] bArrA0F11 = null;
                String[] strArrA0H = null;
                while (parcel.dataPosition() < iA0010) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 2) {
                        bArrA0F9 = C2HF.A0F(parcel, i8);
                    } else if (c6 == 3) {
                        bArrA0F10 = C2HF.A0F(parcel, i8);
                    } else if (c6 == 4) {
                        bArrA0F11 = C2HF.A0F(parcel, i8);
                    } else if (c6 != 5) {
                        C2HF.A09(parcel, i8);
                    } else {
                        strArrA0H = C2HF.A0H(parcel, i8);
                    }
                }
                C2HF.A08(parcel, iA0010);
                PMQ pmqA0f5 = AbstractC44814L6t.A0f(bArrA0F9);
                PMQ pmqA0f6 = AbstractC44814L6t.A0f(bArrA0F10);
                PMQ pmqA0f7 = AbstractC44814L6t.A0f(bArrA0F11);
                AuthenticatorAttestationResponse authenticatorAttestationResponse = new AuthenticatorAttestationResponse();
                C1ZW.A02(pmqA0f5);
                authenticatorAttestationResponse.A00 = pmqA0f5;
                C1ZW.A02(pmqA0f6);
                authenticatorAttestationResponse.A01 = pmqA0f6;
                C1ZW.A02(pmqA0f7);
                authenticatorAttestationResponse.A02 = pmqA0f7;
                C1ZW.A02(strArrA0H);
                authenticatorAttestationResponse.A03 = strArrA0H;
                zzmVar = authenticatorAttestationResponse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                int iA0011 = C2HF.A00(parcel);
                int iA012 = 0;
                String strA05 = null;
                int iA013 = 0;
                while (parcel.dataPosition() < iA0011) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 2) {
                        iA012 = AbstractC44813L6s.A01(parcel, i9);
                    } else if (c7 == 3) {
                        strA05 = C2HF.A05(parcel, i9);
                    } else if (c7 != 4) {
                        C2HF.A09(parcel, i9);
                    } else {
                        iA013 = AbstractC44814L6t.A01(parcel, i9);
                    }
                }
                C2HF.A08(parcel, iA0011);
                AuthenticatorErrorResponse authenticatorErrorResponse = new AuthenticatorErrorResponse();
                try {
                    for (ErrorCode errorCode : ErrorCode.values()) {
                        if (iA012 == errorCode.zzb) {
                            authenticatorErrorResponse.A01 = errorCode;
                            authenticatorErrorResponse.A02 = strA05;
                            authenticatorErrorResponse.A00 = iA013;
                            zzmVar = authenticatorErrorResponse;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            synchronized (AnonymousClass085.A00) {
                            }
                        }
                    }
                    throw new MLm(String.format(Locale.US, "Error code %d is not supported", AnonymousClass001.A1Z(iA012)));
                } catch (MLm e2) {
                    throw new IllegalArgumentException(e2);
                }
            case 12:
                int iA0012 = C2HF.A00(parcel);
                String strA052 = null;
                Boolean boolValueOf = null;
                String strA053 = null;
                String strA0j2 = null;
                while (parcel.dataPosition() < iA0012) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 2) {
                        strA052 = C2HF.A05(parcel, i10);
                    } else if (c8 == 3) {
                        int iA014 = C2HF.A01(parcel, i10);
                        if (iA014 == 0) {
                            boolValueOf = null;
                        } else {
                            C2HF.A0C(parcel, iA014, 4);
                            boolValueOf = Boolean.valueOf(C18P.A1S(parcel));
                        }
                    } else if (c8 != 4) {
                        strA0j2 = AbstractC44814L6t.A0j(parcel, strA0j2, c8, 5, i10);
                    } else {
                        strA053 = C2HF.A05(parcel, i10);
                    }
                }
                C2HF.A08(parcel, iA0012);
                zzmVar = new AuthenticatorSelectionCriteria(strA052, strA053, boolValueOf, strA0j2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                try {
                    zzmVar = COSEAlgorithmIdentifier.A00(parcel.readInt());
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (C46682MLl e3) {
                    illegalArgumentException = AnonymousClass001.A0U(e3);
                    synchronized (AnonymousClass085.A00) {
                    }
                }
                break;
            case 14:
                int iA0013 = C2HF.A00(parcel);
                byte[] bArrA0F12 = null;
                byte[] bArrA0F13 = null;
                byte[] bArrA0F14 = null;
                long jA06 = 0;
                while (parcel.dataPosition() < iA0013) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 1) {
                        jA06 = AbstractC44814L6t.A06(parcel, i11);
                    } else if (c9 == 2) {
                        bArrA0F12 = C2HF.A0F(parcel, i11);
                    } else if (c9 == 3) {
                        bArrA0F13 = C2HF.A0F(parcel, i11);
                    } else if (c9 != 4) {
                        C2HF.A09(parcel, i11);
                    } else {
                        bArrA0F14 = C2HF.A0F(parcel, i11);
                    }
                }
                C2HF.A08(parcel, iA0013);
                zzmVar = new zzq(bArrA0F12, bArrA0F13, bArrA0F14, jA06);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                int iA0014 = C2HF.A00(parcel);
                ArrayList arrayListA072 = null;
                while (parcel.dataPosition() < iA0014) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        C2HF.A09(parcel, i12);
                    } else {
                        arrayListA072 = C2HF.A07(parcel, zzq.CREATOR, i12);
                    }
                }
                C2HF.A08(parcel, iA0014);
                zzs zzsVar2 = new zzs();
                C1ZW.A02(arrayListA072);
                zzsVar2.A00 = arrayListA072;
                zzmVar = zzsVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                int iA0015 = C2HF.A00(parcel);
                while (parcel.dataPosition() < iA0015) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        C2HF.A09(parcel, i13);
                    } else {
                        C2HF.A0E(parcel, i13);
                    }
                }
                C2HF.A08(parcel, iA0015);
                zzmVar = new zzu();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                int i14 = parcel.readInt();
                try {
                    ErrorCode[] errorCodeArrValues = ErrorCode.values();
                    int length2 = errorCodeArrValues.length;
                    for (int i15 = 0; i15 < length2; i15++) {
                        zzmVar = errorCodeArrValues[i15];
                        if (i14 == zzmVar.zzb) {
                            synchronized (AnonymousClass085.A00) {
                            }
                        }
                    }
                    throw new MLm(String.format(Locale.US, "Error code %d is not supported", AnonymousClass001.A1Z(i14)));
                } catch (MLm e4) {
                    illegalArgumentException = new IllegalArgumentException(e4);
                    synchronized (AnonymousClass085.A00) {
                    }
                    throw illegalArgumentException;
                }
            case 18:
                int iA0016 = C2HF.A00(parcel);
                String strA0g = null;
                while (parcel.dataPosition() < iA0016) {
                    int i16 = parcel.readInt();
                    strA0g = AbstractC44815L6u.A0g(parcel, strA0g, (char) i16, i16);
                }
                C2HF.A08(parcel, iA0016);
                zzmVar = new FidoAppIdExtension();
                C1ZW.A02(strA0g);
                zzmVar.A00 = strA0g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                int iA0017 = C2HF.A00(parcel);
                String strA0g2 = null;
                int iA015 = 0;
                while (parcel.dataPosition() < iA0017) {
                    int i17 = parcel.readInt();
                    char c10 = (char) i17;
                    if (c10 != 1) {
                        strA0g2 = AbstractC44815L6u.A0g(parcel, strA0g2, c10, i17);
                    } else {
                        iA015 = AbstractC44813L6s.A01(parcel, i17);
                    }
                }
                C2HF.A08(parcel, iA0017);
                zzbv zzbvVar = new zzbv();
                zzbvVar.A00 = iA015;
                zzbvVar.A01 = strA0g2;
                zzmVar = zzbvVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                zzmVar = new zzbk();
                zzmVar.A01 = parcel.readString();
                zzmVar.A02 = parcel.readString();
                zzmVar.A00 = parcel.readString();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                int iA0018 = C2HF.A00(parcel);
                IBinder iBinderA03 = null;
                IBinder iBinderA032 = null;
                PendingIntent pendingIntent = null;
                String strA0j3 = null;
                int iA016 = 0;
                while (parcel.dataPosition() < iA0018) {
                    int i18 = parcel.readInt();
                    char c11 = (char) i18;
                    if (c11 == 1) {
                        iA016 = AbstractC44813L6s.A01(parcel, i18);
                    } else if (c11 == 2) {
                        iBinderA03 = C2HF.A03(parcel, i18);
                    } else if (c11 == 3) {
                        iBinderA032 = C2HF.A03(parcel, i18);
                    } else if (c11 != 4) {
                        strA0j3 = AbstractC44814L6t.A0j(parcel, strA0j3, c11, 6, i18);
                    } else {
                        pendingIntent = (PendingIntent) C2HF.A04(parcel, PendingIntent.CREATOR, i18);
                    }
                }
                C2HF.A08(parcel, iA0018);
                zzmVar = new zzee(pendingIntent, iBinderA03, iBinderA032, strA0j3, iA016);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                int iA0019 = C2HF.A00(parcel);
                LocationRequest locationRequest = null;
                long jA062 = Long.MAX_VALUE;
                ArrayList arrayListA073 = null;
                boolean zA0E2 = false;
                boolean zA0E3 = false;
                boolean zA0E4 = false;
                boolean zA0E5 = false;
                while (parcel.dataPosition() < iA0019) {
                    int i19 = parcel.readInt();
                    char c12 = (char) i19;
                    if (c12 == 1) {
                        locationRequest = (LocationRequest) C2HF.A04(parcel, LocationRequest.CREATOR, i19);
                    } else if (c12 == 5) {
                        arrayListA073 = C2HF.A07(parcel, ClientIdentity.CREATOR, i19);
                    } else if (c12 == '\b') {
                        zA0E2 = C2HF.A0E(parcel, i19);
                    } else if (c12 != '\t') {
                        switch (c12) {
                            case 11:
                                zA0E4 = C2HF.A0E(parcel, i19);
                                break;
                            case '\f':
                                zA0E5 = C2HF.A0E(parcel, i19);
                                break;
                            case '\r':
                                C2HF.A05(parcel, i19);
                                break;
                            case 14:
                                jA062 = AbstractC44814L6t.A06(parcel, i19);
                                break;
                            default:
                                C2HF.A09(parcel, i19);
                                break;
                        }
                    } else {
                        zA0E3 = C2HF.A0E(parcel, i19);
                    }
                }
                C2HF.A08(parcel, iA0019);
                zzmVar = new zzeg(locationRequest, arrayListA073, jA062, zA0E2, zA0E3, zA0E4, zA0E5);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                int iA0020 = C2HF.A00(parcel);
                zzeg zzegVar = null;
                IBinder iBinderA033 = null;
                IBinder iBinderA034 = null;
                PendingIntent pendingIntent2 = null;
                IBinder iBinderA035 = null;
                String strA054 = null;
                int iA017 = 1;
                while (parcel.dataPosition() < iA0020) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 1:
                            iA017 = AbstractC44813L6s.A01(parcel, i20);
                            break;
                        case 2:
                            zzegVar = (zzeg) C2HF.A04(parcel, zzeg.CREATOR, i20);
                            break;
                        case 3:
                            iBinderA033 = C2HF.A03(parcel, i20);
                            break;
                        case 4:
                            pendingIntent2 = (PendingIntent) C2HF.A04(parcel, PendingIntent.CREATOR, i20);
                            break;
                        case 5:
                            iBinderA034 = C2HF.A03(parcel, i20);
                            break;
                        case 6:
                            iBinderA035 = C2HF.A03(parcel, i20);
                            break;
                        case 7:
                        default:
                            C2HF.A09(parcel, i20);
                            break;
                        case '\b':
                            strA054 = C2HF.A05(parcel, i20);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0020);
                zzmVar = new zzei(pendingIntent2, iBinderA033, iBinderA034, iBinderA035, zzegVar, strA054, iA017);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                int iA0021 = C2HF.A00(parcel);
                String strA055 = null;
                String strA056 = null;
                String strA057 = null;
                ArrayList arrayListA074 = null;
                zze zzeVar = null;
                int iA018 = 0;
                while (parcel.dataPosition() < iA0021) {
                    int i21 = parcel.readInt();
                    char c13 = (char) i21;
                    if (c13 == 1) {
                        iA018 = AbstractC44813L6s.A01(parcel, i21);
                    } else if (c13 == 3) {
                        strA055 = C2HF.A05(parcel, i21);
                    } else if (c13 == 4) {
                        strA056 = C2HF.A05(parcel, i21);
                    } else if (c13 == 6) {
                        strA057 = C2HF.A05(parcel, i21);
                    } else if (c13 == 7) {
                        zzeVar = (zze) C2HF.A04(parcel, zze.CREATOR, i21);
                    } else if (c13 != '\b') {
                        C2HF.A09(parcel, i21);
                    } else {
                        arrayListA074 = C2HF.A07(parcel, Feature.CREATOR, i21);
                    }
                }
                C2HF.A08(parcel, iA0021);
                C24750yX.A0G(strA055, 2);
                zze zzeVar2 = new zze();
                if (zzeVar != null && zzeVar.A01 != null) {
                    throw AnonymousClass001.A0L("Failed requirement.");
                }
                zzeVar2.A00 = iA018;
                zzeVar2.A02 = strA055;
                zzeVar2.A03 = strA056;
                if (strA057 == null) {
                    strA057 = zzeVar != null ? zzeVar.A04 : null;
                }
                zzeVar2.A04 = strA057;
                List list = arrayListA074;
                if (arrayListA074 == null) {
                    if (zzeVar != null) {
                        List list2 = zzeVar.A05;
                        list = list2;
                        if (list2 == null) {
                            AbstractC46510MCc abstractC46510MCc = AbstractC46508MCa.A00;
                            AbstractC46508MCa abstractC46508MCa2 = MCY.A02;
                            C24750yX.A0C(abstractC46508MCa2);
                            list = abstractC46508MCa2;
                        }
                    }
                    synchronized (AnonymousClass085.A00) {
                    }
                }
                AbstractC46510MCc abstractC46510MCc2 = AbstractC46508MCa.A00;
                if (list instanceof AbstractC50294OKp) {
                    AbstractC46508MCa abstractC46508MCa3 = (AbstractC46508MCa) ((AbstractC50294OKp) list);
                    boolean z = abstractC46508MCa3 instanceof MCY;
                    abstractC46508MCa = abstractC46508MCa3;
                    if (!z) {
                        array = abstractC46508MCa3.toArray();
                        length = array.length;
                    }
                    zzeVar2.A05 = abstractC46508MCa;
                    zzeVar2.A01 = zzeVar;
                    zzmVar = zzeVar2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    synchronized (AnonymousClass085.A00) {
                    }
                } else {
                    array = list.toArray();
                    length = array.length;
                    for (int i22 = 0; i22 < length; i22++) {
                        if (array[i22] == null) {
                            StringBuilder sbA0l = AnonymousClass001.A0l(String.valueOf(i22).length() + 9);
                            sbA0l.append("at index ");
                            throw AnonymousClass001.A0R(AbstractC93734aB.A1A(sbA0l, i22));
                        }
                    }
                }
                if (length == 0) {
                    abstractC46508MCa = MCY.A02;
                } else {
                    MCY mcy = new MCY();
                    mcy.A01 = array;
                    mcy.A00 = length;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC46508MCa = mcy;
                }
                zzeVar2.A05 = abstractC46508MCa;
                zzeVar2.A01 = zzeVar;
                zzmVar = zzeVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                int iA0022 = C2HF.A00(parcel);
                Status status = null;
                while (parcel.dataPosition() < iA0022) {
                    int i23 = parcel.readInt();
                    if (((char) i23) != 1) {
                        C2HF.A09(parcel, i23);
                    } else {
                        status = (Status) C2HF.A04(parcel, Status.CREATOR, i23);
                    }
                }
                C2HF.A08(parcel, iA0022);
                zzl zzlVar = new zzl();
                zzlVar.A00 = status;
                zzmVar = zzlVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                int iA0023 = C2HF.A00(parcel);
                long jA063 = 0;
                int iA019 = 0;
                int iA0110 = 0;
                int iA0111 = 0;
                int iA0112 = 0;
                while (parcel.dataPosition() < iA0023) {
                    int i24 = parcel.readInt();
                    char c14 = (char) i24;
                    if (c14 == 2) {
                        iA019 = AbstractC44813L6s.A01(parcel, i24);
                    } else if (c14 == 3) {
                        iA0110 = AbstractC44814L6t.A01(parcel, i24);
                    } else if (c14 == 4) {
                        iA0111 = AbstractC44814L6t.A01(parcel, i24);
                    } else if (c14 == 5) {
                        jA063 = AbstractC44814L6t.A06(parcel, i24);
                    } else if (c14 != 6) {
                        C2HF.A09(parcel, i24);
                    } else {
                        iA0112 = AbstractC44814L6t.A01(parcel, i24);
                    }
                }
                C2HF.A08(parcel, iA0023);
                zzmVar = new zzd();
                zzmVar.A00 = iA019;
                zzmVar.A01 = iA0110;
                zzmVar.A02 = iA0111;
                zzmVar.A04 = jA063;
                zzmVar.A03 = iA0112;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                int iA0024 = C2HF.A00(parcel);
                int iA0113 = 0;
                int iA0114 = 0;
                int iA0115 = 0;
                int iA0116 = 0;
                float f = 0.0f;
                while (parcel.dataPosition() < iA0024) {
                    int i25 = parcel.readInt();
                    char c15 = (char) i25;
                    if (c15 == 2) {
                        iA0113 = AbstractC44813L6s.A01(parcel, i25);
                    } else if (c15 == 3) {
                        iA0114 = AbstractC44814L6t.A01(parcel, i25);
                    } else if (c15 == 4) {
                        iA0115 = AbstractC44814L6t.A01(parcel, i25);
                    } else if (c15 == 5) {
                        iA0116 = AbstractC44814L6t.A01(parcel, i25);
                    } else if (c15 != 6) {
                        C2HF.A09(parcel, i25);
                    } else {
                        C2HF.A0D(parcel, i25, 4);
                        f = parcel.readFloat();
                    }
                }
                C2HF.A08(parcel, iA0024);
                com.google.android.gms.internal.mlkit_vision_text_common.zzf zzfVar3 = new com.google.android.gms.internal.mlkit_vision_text_common.zzf();
                zzfVar3.A01 = iA0113;
                zzfVar3.A02 = iA0114;
                zzfVar3.A03 = iA0115;
                zzfVar3.A04 = iA0116;
                zzfVar3.A00 = f;
                zzmVar = zzfVar3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                int iA0025 = C2HF.A00(parcel);
                zzr[] zzrVarArr = null;
                com.google.android.gms.internal.mlkit_vision_text_common.zzf zzfVar4 = null;
                com.google.android.gms.internal.mlkit_vision_text_common.zzf zzfVar5 = null;
                com.google.android.gms.internal.mlkit_vision_text_common.zzf zzfVar6 = null;
                String strA058 = null;
                String strA059 = null;
                float fA00 = 0.0f;
                int iA0117 = 0;
                boolean zA0E6 = false;
                int iA0118 = 0;
                int iA0119 = 0;
                while (parcel.dataPosition() < iA0025) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            zzrVarArr = (zzr[]) C2HF.A0G(parcel, zzr.CREATOR, i26);
                            break;
                        case 3:
                            zzfVar4 = (com.google.android.gms.internal.mlkit_vision_text_common.zzf) C2HF.A04(parcel, com.google.android.gms.internal.mlkit_vision_text_common.zzf.CREATOR, i26);
                            break;
                        case 4:
                            zzfVar5 = (com.google.android.gms.internal.mlkit_vision_text_common.zzf) C2HF.A04(parcel, com.google.android.gms.internal.mlkit_vision_text_common.zzf.CREATOR, i26);
                            break;
                        case 5:
                            zzfVar6 = (com.google.android.gms.internal.mlkit_vision_text_common.zzf) C2HF.A04(parcel, com.google.android.gms.internal.mlkit_vision_text_common.zzf.CREATOR, i26);
                            break;
                        case 6:
                            strA058 = C2HF.A05(parcel, i26);
                            break;
                        case 7:
                            fA00 = A00(parcel, i26);
                            break;
                        case '\b':
                            strA059 = C2HF.A05(parcel, i26);
                            break;
                        case '\t':
                            iA0117 = AbstractC44813L6s.A01(parcel, i26);
                            break;
                        case '\n':
                            zA0E6 = C2HF.A0E(parcel, i26);
                            break;
                        case 11:
                            iA0118 = AbstractC44813L6s.A01(parcel, i26);
                            break;
                        case '\f':
                            iA0119 = AbstractC44813L6s.A01(parcel, i26);
                            break;
                        default:
                            C2HF.A09(parcel, i26);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0025);
                com.google.android.gms.internal.mlkit_vision_text_common.zzl zzlVar2 = new com.google.android.gms.internal.mlkit_vision_text_common.zzl();
                zzlVar2.A0A = zzrVarArr;
                zzlVar2.A04 = zzfVar4;
                zzlVar2.A05 = zzfVar5;
                zzlVar2.A06 = zzfVar6;
                zzlVar2.A07 = strA058;
                zzlVar2.A00 = fA00;
                zzlVar2.A08 = strA059;
                zzlVar2.A01 = iA0117;
                zzlVar2.A09 = zA0E6;
                zzlVar2.A02 = iA0118;
                zzlVar2.A03 = iA0119;
                zzmVar = zzlVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                int iA0026 = C2HF.A00(parcel);
                long jA064 = 0;
                int iA0120 = 0;
                int iA0121 = 0;
                int iA0122 = 0;
                int iA0123 = 0;
                while (parcel.dataPosition() < iA0026) {
                    int i27 = parcel.readInt();
                    char c16 = (char) i27;
                    if (c16 == 1) {
                        iA0120 = AbstractC44813L6s.A01(parcel, i27);
                    } else if (c16 == 2) {
                        iA0121 = AbstractC44813L6s.A01(parcel, i27);
                    } else if (c16 == 3) {
                        iA0122 = AbstractC44814L6t.A01(parcel, i27);
                    } else if (c16 == 4) {
                        iA0123 = AbstractC44814L6t.A01(parcel, i27);
                    } else if (c16 != 5) {
                        C2HF.A09(parcel, i27);
                    } else {
                        jA064 = AbstractC44814L6t.A06(parcel, i27);
                    }
                }
                C2HF.A08(parcel, iA0026);
                zznl zznlVar = new zznl();
                zznlVar.A00 = iA0120;
                zznlVar.A01 = iA0121;
                zznlVar.A02 = iA0122;
                zznlVar.A03 = iA0123;
                zznlVar.A04 = jA064;
                zzmVar = zznlVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                int iA0027 = C2HF.A00(parcel);
                ArrayList arrayListA075 = null;
                String strA0510 = null;
                Rect rect = null;
                ArrayList arrayListA076 = null;
                String strA0511 = null;
                while (parcel.dataPosition() < iA0027) {
                    int i28 = parcel.readInt();
                    char c17 = (char) i28;
                    if (c17 == 1) {
                        strA0510 = C2HF.A05(parcel, i28);
                    } else if (c17 == 2) {
                        rect = (Rect) C2HF.A04(parcel, Rect.CREATOR, i28);
                    } else if (c17 == 3) {
                        arrayListA076 = C2HF.A07(parcel, Point.CREATOR, i28);
                    } else if (c17 == 4) {
                        strA0511 = C2HF.A05(parcel, i28);
                    } else if (c17 != 5) {
                        C2HF.A09(parcel, i28);
                    } else {
                        arrayListA075 = C2HF.A07(parcel, zznv.CREATOR, i28);
                    }
                }
                C2HF.A08(parcel, iA0027);
                zznr zznrVar = new zznr();
                zznrVar.A01 = strA0510;
                zznrVar.A00 = rect;
                zznrVar.A03 = arrayListA076;
                zznrVar.A02 = strA0511;
                zznrVar.A04 = arrayListA075;
                zzmVar = zznrVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                int iA0028 = C2HF.A00(parcel);
                String strA0512 = null;
                Rect rect2 = null;
                ArrayList arrayListA077 = null;
                String strA0j4 = null;
                while (parcel.dataPosition() < iA0028) {
                    int i29 = parcel.readInt();
                    char c18 = (char) i29;
                    if (c18 == 1) {
                        strA0512 = C2HF.A05(parcel, i29);
                    } else if (c18 == 2) {
                        rect2 = (Rect) C2HF.A04(parcel, Rect.CREATOR, i29);
                    } else if (c18 != 3) {
                        strA0j4 = AbstractC44814L6t.A0j(parcel, strA0j4, c18, 4, i29);
                    } else {
                        arrayListA077 = C2HF.A07(parcel, Point.CREATOR, i29);
                    }
                }
                C2HF.A08(parcel, iA0028);
                zznt zzntVar = new zznt();
                zzntVar.A01 = strA0512;
                zzntVar.A00 = rect2;
                zzntVar.A03 = arrayListA077;
                zzntVar.A02 = strA0j4;
                zzmVar = zzntVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                int iA0029 = C2HF.A00(parcel);
                ArrayList arrayListA078 = null;
                String strA0513 = null;
                Rect rect3 = null;
                ArrayList arrayListA079 = null;
                String strA0514 = null;
                while (parcel.dataPosition() < iA0029) {
                    int i30 = parcel.readInt();
                    char c19 = (char) i30;
                    if (c19 == 1) {
                        strA0513 = C2HF.A05(parcel, i30);
                    } else if (c19 == 2) {
                        rect3 = (Rect) C2HF.A04(parcel, Rect.CREATOR, i30);
                    } else if (c19 == 3) {
                        arrayListA079 = C2HF.A07(parcel, Point.CREATOR, i30);
                    } else if (c19 == 4) {
                        strA0514 = C2HF.A05(parcel, i30);
                    } else if (c19 != 5) {
                        C2HF.A09(parcel, i30);
                    } else {
                        arrayListA078 = C2HF.A07(parcel, zznt.CREATOR, i30);
                    }
                }
                C2HF.A08(parcel, iA0029);
                zznv zznvVar = new zznv();
                zznvVar.A01 = strA0513;
                zznvVar.A00 = rect3;
                zznvVar.A03 = arrayListA079;
                zznvVar.A02 = strA0514;
                zznvVar.A04 = arrayListA078;
                zzmVar = zznvVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                int iA0030 = C2HF.A00(parcel);
                String strA0515 = null;
                ArrayList arrayListA0710 = null;
                while (parcel.dataPosition() < iA0030) {
                    int i31 = parcel.readInt();
                    char c20 = (char) i31;
                    if (c20 == 1) {
                        strA0515 = C2HF.A05(parcel, i31);
                    } else if (c20 != 2) {
                        C2HF.A09(parcel, i31);
                    } else {
                        arrayListA0710 = C2HF.A07(parcel, zznr.CREATOR, i31);
                    }
                }
                C2HF.A08(parcel, iA0030);
                zznx zznxVar = new zznx();
                zznxVar.A00 = strA0515;
                zznxVar.A01 = arrayListA0710;
                zzmVar = zznxVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                int iA0031 = C2HF.A00(parcel);
                while (parcel.dataPosition() < iA0031) {
                    C2HF.A09(parcel, parcel.readInt());
                }
                C2HF.A08(parcel, iA0031);
                zzmVar = new zzn();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                int iA0032 = C2HF.A00(parcel);
                String strA0g3 = null;
                while (parcel.dataPosition() < iA0032) {
                    int i32 = parcel.readInt();
                    strA0g3 = AbstractC44815L6u.A0g(parcel, strA0g3, (char) i32, i32);
                }
                C2HF.A08(parcel, iA0032);
                zzp zzpVar = new zzp();
                zzpVar.A00 = strA0g3;
                zzmVar = zzpVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                int iA0033 = C2HF.A00(parcel);
                zzn[] zznVarArr = null;
                com.google.android.gms.internal.mlkit_vision_text_common.zzf zzfVar7 = null;
                com.google.android.gms.internal.mlkit_vision_text_common.zzf zzfVar8 = null;
                String strA0516 = null;
                String strA0517 = null;
                float fA002 = 0.0f;
                boolean zA0E7 = false;
                while (parcel.dataPosition() < iA0033) {
                    int i33 = parcel.readInt();
                    switch ((char) i33) {
                        case 2:
                            zznVarArr = (zzn[]) C2HF.A0G(parcel, zzn.CREATOR, i33);
                            break;
                        case 3:
                            zzfVar7 = (com.google.android.gms.internal.mlkit_vision_text_common.zzf) C2HF.A04(parcel, com.google.android.gms.internal.mlkit_vision_text_common.zzf.CREATOR, i33);
                            break;
                        case 4:
                            zzfVar8 = (com.google.android.gms.internal.mlkit_vision_text_common.zzf) C2HF.A04(parcel, com.google.android.gms.internal.mlkit_vision_text_common.zzf.CREATOR, i33);
                            break;
                        case 5:
                            strA0516 = C2HF.A05(parcel, i33);
                            break;
                        case 6:
                            fA002 = A00(parcel, i33);
                            break;
                        case 7:
                            strA0517 = C2HF.A05(parcel, i33);
                            break;
                        case '\b':
                            zA0E7 = C2HF.A0E(parcel, i33);
                            break;
                        default:
                            C2HF.A09(parcel, i33);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0033);
                zzr zzrVar = new zzr();
                zzrVar.A06 = zznVarArr;
                zzrVar.A01 = zzfVar7;
                zzrVar.A02 = zzfVar8;
                zzrVar.A03 = strA0516;
                zzrVar.A00 = fA002;
                zzrVar.A04 = strA0517;
                zzrVar.A05 = zA0E7;
                zzmVar = zzrVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                int iA0034 = C2HF.A00(parcel);
                int iA0124 = 0;
                boolean zA1T = false;
                while (parcel.dataPosition() < iA0034) {
                    int i34 = parcel.readInt();
                    char c21 = (char) i34;
                    if (c21 != 2) {
                        zA1T = AbstractC44814L6t.A1T(parcel, c21, 3, i34, zA1T);
                    } else {
                        iA0124 = AbstractC44813L6s.A01(parcel, i34);
                    }
                }
                C2HF.A08(parcel, iA0034);
                zzmVar = new zzk();
                zzmVar.A00 = iA0124;
                zzmVar.A01 = zA1T;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                int iA0035 = C2HF.A00(parcel);
                long jA065 = 0;
                int iA0125 = 0;
                int iA0126 = 0;
                int iA0127 = 0;
                int iA0128 = 0;
                while (parcel.dataPosition() < iA0035) {
                    int i35 = parcel.readInt();
                    char c22 = (char) i35;
                    if (c22 == 2) {
                        iA0125 = AbstractC44813L6s.A01(parcel, i35);
                    } else if (c22 == 3) {
                        iA0126 = AbstractC44814L6t.A01(parcel, i35);
                    } else if (c22 == 4) {
                        iA0127 = AbstractC44814L6t.A01(parcel, i35);
                    } else if (c22 == 5) {
                        jA065 = AbstractC44814L6t.A06(parcel, i35);
                    } else if (c22 != 6) {
                        C2HF.A09(parcel, i35);
                    } else {
                        iA0128 = AbstractC44814L6t.A01(parcel, i35);
                    }
                }
                C2HF.A08(parcel, iA0035);
                zzmVar = new com.google.android.gms.internal.vision.zzs();
                zzmVar.A00 = iA0125;
                zzmVar.A01 = iA0126;
                zzmVar.A02 = iA0127;
                zzmVar.A04 = jA065;
                zzmVar.A03 = iA0128;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                int iA0036 = C2HF.A00(parcel);
                zze zzeVar3 = null;
                long jA066 = Long.MAX_VALUE;
                int iA0129 = 0;
                boolean zA0E8 = false;
                while (parcel.dataPosition() < iA0036) {
                    int i36 = parcel.readInt();
                    char c23 = (char) i36;
                    if (c23 == 1) {
                        jA066 = AbstractC44814L6t.A06(parcel, i36);
                    } else if (c23 == 2) {
                        iA0129 = AbstractC44813L6s.A01(parcel, i36);
                    } else if (c23 == 3) {
                        zA0E8 = C2HF.A0E(parcel, i36);
                    } else if (c23 != 5) {
                        C2HF.A09(parcel, i36);
                    } else {
                        zzeVar3 = (zze) C2HF.A04(parcel, zze.CREATOR, i36);
                    }
                }
                C2HF.A08(parcel, iA0036);
                LastLocationRequest lastLocationRequest = new LastLocationRequest();
                lastLocationRequest.A01 = jA066;
                lastLocationRequest.A00 = iA0129;
                lastLocationRequest.A03 = zA0E8;
                lastLocationRequest.A02 = zzeVar3;
                zzmVar = lastLocationRequest;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                int iA0037 = C2HF.A00(parcel);
                WorkSource workSource = new WorkSource();
                zze zzeVar4 = null;
                long jA067 = -1;
                long jA068 = Long.MAX_VALUE;
                long jA069 = Long.MAX_VALUE;
                long jA0610 = 0;
                long jA0611 = 600000;
                long jA0612 = 3600000;
                int iA0130 = 102;
                int iA0131 = Integer.MAX_VALUE;
                float fA003 = 0.0f;
                boolean zA0E9 = false;
                int iA0132 = 0;
                int iA0133 = 0;
                boolean zA0E10 = false;
                while (parcel.dataPosition() < iA0037) {
                    int i37 = parcel.readInt();
                    switch ((char) i37) {
                        case 1:
                            iA0130 = AbstractC44813L6s.A01(parcel, i37);
                            break;
                        case 2:
                            jA0612 = AbstractC44814L6t.A06(parcel, i37);
                            break;
                        case 3:
                            jA0611 = AbstractC44814L6t.A06(parcel, i37);
                            break;
                        case 4:
                        case 14:
                        default:
                            C2HF.A09(parcel, i37);
                            break;
                        case 5:
                            jA068 = AbstractC44814L6t.A06(parcel, i37);
                            break;
                        case 6:
                            iA0131 = AbstractC44813L6s.A01(parcel, i37);
                            break;
                        case 7:
                            fA003 = A00(parcel, i37);
                            break;
                        case '\b':
                            jA0610 = AbstractC44814L6t.A06(parcel, i37);
                            break;
                        case '\t':
                            zA0E9 = C2HF.A0E(parcel, i37);
                            break;
                        case '\n':
                            jA069 = AbstractC44814L6t.A06(parcel, i37);
                            break;
                        case 11:
                            jA067 = AbstractC44814L6t.A06(parcel, i37);
                            break;
                        case '\f':
                            iA0132 = AbstractC44813L6s.A01(parcel, i37);
                            break;
                        case '\r':
                            iA0133 = AbstractC44813L6s.A01(parcel, i37);
                            break;
                        case 15:
                            zA0E10 = C2HF.A0E(parcel, i37);
                            break;
                        case 16:
                            workSource = (WorkSource) C2HF.A04(parcel, WorkSource.CREATOR, i37);
                            break;
                        case 17:
                            zzeVar4 = (zze) C2HF.A04(parcel, zze.CREATOR, i37);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0037);
                zzmVar = new LocationRequest(workSource, zzeVar4, fA003, iA0130, iA0131, iA0132, iA0133, jA0612, jA0611, jA0610, jA068, jA069, jA067, zA0E9, zA0E10);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                int iA0038 = C2HF.A00(parcel);
                List listA07 = LocationResult.A01;
                while (parcel.dataPosition() < iA0038) {
                    int i38 = parcel.readInt();
                    if (((char) i38) != 1) {
                        C2HF.A09(parcel, i38);
                    } else {
                        listA07 = C2HF.A07(parcel, Location.CREATOR, i38);
                    }
                }
                C2HF.A08(parcel, iA0038);
                LocationResult locationResult = new LocationResult();
                locationResult.A00 = listA07;
                zzmVar = locationResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                int iA0039 = C2HF.A00(parcel);
                boolean zA0E11 = false;
                ArrayList arrayListA0711 = null;
                boolean zA1T2 = false;
                while (parcel.dataPosition() < iA0039) {
                    int i39 = parcel.readInt();
                    char c24 = (char) i39;
                    if (c24 == 1) {
                        arrayListA0711 = C2HF.A07(parcel, LocationRequest.CREATOR, i39);
                    } else if (c24 != 2) {
                        zA1T2 = AbstractC44814L6t.A1T(parcel, c24, 3, i39, zA1T2);
                    } else {
                        zA0E11 = C2HF.A0E(parcel, i39);
                    }
                }
                C2HF.A08(parcel, iA0039);
                zzmVar = new LocationSettingsRequest();
                zzmVar.A00 = arrayListA0711;
                zzmVar.A01 = zA0E11;
                zzmVar.A02 = zA1T2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                int iA0040 = C2HF.A00(parcel);
                Status status2 = null;
                LocationSettingsStates locationSettingsStates = null;
                while (parcel.dataPosition() < iA0040) {
                    int i40 = parcel.readInt();
                    char c25 = (char) i40;
                    if (c25 == 1) {
                        status2 = (Status) C2HF.A04(parcel, Status.CREATOR, i40);
                    } else if (c25 != 2) {
                        C2HF.A09(parcel, i40);
                    } else {
                        locationSettingsStates = (LocationSettingsStates) C2HF.A04(parcel, LocationSettingsStates.CREATOR, i40);
                    }
                }
                C2HF.A08(parcel, iA0040);
                LocationSettingsResult locationSettingsResult = new LocationSettingsResult();
                locationSettingsResult.A00 = status2;
                locationSettingsResult.A01 = locationSettingsStates;
                zzmVar = locationSettingsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                int iA0041 = C2HF.A00(parcel);
                boolean zA0E12 = false;
                boolean zA0E13 = false;
                boolean zA0E14 = false;
                boolean zA0E15 = false;
                boolean zA0E16 = false;
                boolean zA0E17 = false;
                while (parcel.dataPosition() < iA0041) {
                    int i41 = parcel.readInt();
                    switch ((char) i41) {
                        case 1:
                            zA0E12 = C2HF.A0E(parcel, i41);
                            break;
                        case 2:
                            zA0E13 = C2HF.A0E(parcel, i41);
                            break;
                        case 3:
                            zA0E14 = C2HF.A0E(parcel, i41);
                            break;
                        case 4:
                            zA0E15 = C2HF.A0E(parcel, i41);
                            break;
                        case 5:
                            zA0E16 = C2HF.A0E(parcel, i41);
                            break;
                        case 6:
                            zA0E17 = C2HF.A0E(parcel, i41);
                            break;
                        default:
                            C2HF.A09(parcel, i41);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0041);
                LocationSettingsStates locationSettingsStates2 = new LocationSettingsStates();
                locationSettingsStates2.A00 = zA0E12;
                locationSettingsStates2.A01 = zA0E13;
                locationSettingsStates2.A02 = zA0E14;
                locationSettingsStates2.A03 = zA0E15;
                locationSettingsStates2.A04 = zA0E16;
                locationSettingsStates2.A05 = zA0E17;
                zzmVar = locationSettingsStates2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                int iA0042 = C2HF.A00(parcel);
                String strA0g4 = null;
                while (parcel.dataPosition() < iA0042) {
                    int i42 = parcel.readInt();
                    strA0g4 = AbstractC44815L6u.A0g(parcel, strA0g4, (char) i42, i42);
                }
                C2HF.A08(parcel, iA0042);
                zza zzaVar = new zza();
                zzaVar.A00 = strA0g4;
                zzmVar = zzaVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                int iA0043 = C2HF.A00(parcel);
                String strA0518 = null;
                byte[] bArrA0F15 = null;
                int iA0134 = 0;
                while (parcel.dataPosition() < iA0043) {
                    int i43 = parcel.readInt();
                    char c26 = (char) i43;
                    if (c26 == 2) {
                        strA0518 = C2HF.A05(parcel, i43);
                    } else if (c26 == 3) {
                        bArrA0F15 = C2HF.A0F(parcel, i43);
                    } else if (c26 != 4) {
                        C2HF.A09(parcel, i43);
                    } else {
                        iA0134 = AbstractC44814L6t.A01(parcel, i43);
                    }
                }
                C2HF.A08(parcel, iA0043);
                HarmfulAppsData harmfulAppsData = new HarmfulAppsData();
                harmfulAppsData.A01 = strA0518;
                harmfulAppsData.A02 = bArrA0F15;
                harmfulAppsData.A00 = iA0134;
                zzmVar = harmfulAppsData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                int iA0044 = C2HF.A00(parcel);
                HarmfulAppsData[] harmfulAppsDataArr = null;
                long jA0613 = 0;
                int iA0135 = 0;
                boolean zA0E18 = false;
                while (parcel.dataPosition() < iA0044) {
                    int i44 = parcel.readInt();
                    char c27 = (char) i44;
                    if (c27 == 2) {
                        jA0613 = AbstractC44814L6t.A06(parcel, i44);
                    } else if (c27 == 3) {
                        harmfulAppsDataArr = (HarmfulAppsData[]) C2HF.A0G(parcel, HarmfulAppsData.CREATOR, i44);
                    } else if (c27 == 4) {
                        iA0135 = AbstractC44814L6t.A01(parcel, i44);
                    } else if (c27 != 5) {
                        C2HF.A09(parcel, i44);
                    } else {
                        zA0E18 = C2HF.A0E(parcel, i44);
                    }
                }
                C2HF.A08(parcel, iA0044);
                com.google.android.gms.safetynet.zzd zzdVar = new com.google.android.gms.safetynet.zzd();
                zzdVar.A01 = jA0613;
                zzdVar.A03 = harmfulAppsDataArr;
                zzdVar.A02 = zA0E18;
                if (!zA0E18) {
                    iA0135 = -1;
                }
                zzdVar.A00 = iA0135;
                zzmVar = zzdVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                int iA0045 = C2HF.A00(parcel);
                String strA0g5 = null;
                while (parcel.dataPosition() < iA0045) {
                    int i45 = parcel.readInt();
                    strA0g5 = AbstractC44815L6u.A0g(parcel, strA0g5, (char) i45, i45);
                }
                C2HF.A08(parcel, iA0045);
                com.google.android.gms.safetynet.zzf zzfVar9 = new com.google.android.gms.safetynet.zzf();
                zzfVar9.A00 = strA0g5;
                zzmVar = zzfVar9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                int iA0046 = C2HF.A00(parcel);
                int iA0136 = 0;
                boolean zA1T3 = false;
                while (parcel.dataPosition() < iA0046) {
                    int i46 = parcel.readInt();
                    char c28 = (char) i46;
                    if (c28 != 2) {
                        zA1T3 = AbstractC44814L6t.A1T(parcel, c28, 3, i46, zA1T3);
                    } else {
                        iA0136 = AbstractC44813L6s.A01(parcel, i46);
                    }
                }
                C2HF.A08(parcel, iA0046);
                com.google.android.gms.safetynet.zzh zzhVar3 = new com.google.android.gms.safetynet.zzh();
                zzhVar3.A00 = iA0136;
                zzhVar3.A01 = zA1T3;
                zzmVar = zzhVar3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                int iA0047 = C2HF.A00(parcel);
                String strA0519 = null;
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArrA0F16 = null;
                long jA0614 = 0;
                while (parcel.dataPosition() < iA0047) {
                    int i47 = parcel.readInt();
                    char c29 = (char) i47;
                    if (c29 == 2) {
                        strA0519 = C2HF.A05(parcel, i47);
                    } else if (c29 == 3) {
                        dataHolder = (DataHolder) C2HF.A04(parcel, DataHolder.CREATOR, i47);
                    } else if (c29 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) C2HF.A04(parcel, ParcelFileDescriptor.CREATOR, i47);
                    } else if (c29 == 5) {
                        jA0614 = AbstractC44814L6t.A06(parcel, i47);
                    } else if (c29 != 6) {
                        C2HF.A09(parcel, i47);
                    } else {
                        bArrA0F16 = C2HF.A0F(parcel, i47);
                    }
                }
                C2HF.A08(parcel, iA0047);
                zzmVar = new SafeBrowsingData();
                zzmVar.A03 = strA0519;
                zzmVar.A02 = dataHolder;
                zzmVar.A01 = parcelFileDescriptor;
                zzmVar.A00 = jA0614;
                zzmVar.A04 = bArrA0F16;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                int iA0048 = C2HF.A00(parcel);
                Intent intent = null;
                int iA0137 = 0;
                int iA0138 = 0;
                while (parcel.dataPosition() < iA0048) {
                    int i48 = parcel.readInt();
                    char c30 = (char) i48;
                    if (c30 == 1) {
                        iA0137 = AbstractC44813L6s.A01(parcel, i48);
                    } else if (c30 == 2) {
                        iA0138 = AbstractC44813L6s.A01(parcel, i48);
                    } else if (c30 != 3) {
                        C2HF.A09(parcel, i48);
                    } else {
                        intent = (Intent) C2HF.A04(parcel, Intent.CREATOR, i48);
                    }
                }
                C2HF.A08(parcel, iA0048);
                zaa zaaVar = new zaa();
                zaaVar.A00 = iA0137;
                zaaVar.A01 = iA0138;
                zaaVar.A02 = intent;
                zzmVar = zaaVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                int iA0049 = C2HF.A00(parcel);
                ArrayList arrayListA06 = null;
                String strA0g6 = null;
                while (parcel.dataPosition() < iA0049) {
                    int i49 = parcel.readInt();
                    char c31 = (char) i49;
                    if (c31 != 1) {
                        strA0g6 = AbstractC44815L6u.A0g(parcel, strA0g6, c31, i49);
                    } else {
                        arrayListA06 = C2HF.A06(parcel, i49);
                    }
                }
                C2HF.A08(parcel, iA0049);
                zag zagVar = new zag();
                zagVar.A01 = arrayListA06;
                zagVar.A00 = strA0g6;
                zzmVar = zagVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                int iA0050 = C2HF.A00(parcel);
                zat zatVar = null;
                int iA0139 = 0;
                while (parcel.dataPosition() < iA0050) {
                    int i50 = parcel.readInt();
                    char c32 = (char) i50;
                    if (c32 == 1) {
                        iA0139 = AbstractC44813L6s.A01(parcel, i50);
                    } else if (c32 != 2) {
                        C2HF.A09(parcel, i50);
                    } else {
                        zatVar = (zat) C2HF.A04(parcel, zat.CREATOR, i50);
                    }
                }
                C2HF.A08(parcel, iA0050);
                zai zaiVar = new zai();
                zaiVar.A00 = iA0139;
                zaiVar.A01 = zatVar;
                zzmVar = zaiVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                int iA0051 = C2HF.A00(parcel);
                ConnectionResult connectionResult = null;
                zav zavVar = null;
                int iA0140 = 0;
                while (parcel.dataPosition() < iA0051) {
                    int i51 = parcel.readInt();
                    char c33 = (char) i51;
                    if (c33 == 1) {
                        iA0140 = AbstractC44813L6s.A01(parcel, i51);
                    } else if (c33 == 2) {
                        connectionResult = (ConnectionResult) C2HF.A04(parcel, ConnectionResult.CREATOR, i51);
                    } else if (c33 != 3) {
                        C2HF.A09(parcel, i51);
                    } else {
                        zavVar = (zav) C2HF.A04(parcel, zav.CREATOR, i51);
                    }
                }
                C2HF.A08(parcel, iA0051);
                zak zakVar = new zak();
                zakVar.A00 = iA0140;
                zakVar.A01 = connectionResult;
                zakVar.A02 = zavVar;
                zzmVar = zakVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                int iA0052 = C2HF.A00(parcel);
                int iA0141 = 0;
                String[] strArrA0H2 = null;
                while (parcel.dataPosition() < iA0052) {
                    int i52 = parcel.readInt();
                    char c34 = (char) i52;
                    if (c34 == 2) {
                        iA0141 = AbstractC44813L6s.A01(parcel, i52);
                    } else if (c34 != 3) {
                        C2HF.A09(parcel, i52);
                    } else {
                        strArrA0H2 = C2HF.A0H(parcel, i52);
                    }
                }
                C2HF.A08(parcel, iA0052);
                zzmVar = new Barcode.Address();
                zzmVar.A00 = iA0141;
                zzmVar.A01 = strArrA0H2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                int iA0053 = C2HF.A00(parcel);
                String strA0520 = null;
                String strA0521 = null;
                Point[] pointArr = null;
                Barcode.Email email = null;
                Barcode.Phone phone = null;
                Barcode.Sms sms = null;
                Barcode.WiFi wiFi = null;
                Barcode.UrlBookmark urlBookmark = null;
                Barcode.GeoPoint geoPoint = null;
                Barcode.CalendarEvent calendarEvent = null;
                Barcode.ContactInfo contactInfo = null;
                Barcode.DriverLicense driverLicense = null;
                byte[] bArrA0F17 = null;
                int iA0142 = 0;
                int iA0143 = 0;
                boolean zA0E19 = false;
                while (parcel.dataPosition() < iA0053) {
                    int i53 = parcel.readInt();
                    switch ((char) i53) {
                        case 2:
                            iA0142 = AbstractC44813L6s.A01(parcel, i53);
                            break;
                        case 3:
                            strA0520 = C2HF.A05(parcel, i53);
                            break;
                        case 4:
                            strA0521 = C2HF.A05(parcel, i53);
                            break;
                        case 5:
                            iA0143 = AbstractC44813L6s.A01(parcel, i53);
                            break;
                        case 6:
                            pointArr = (Point[]) C2HF.A0G(parcel, Point.CREATOR, i53);
                            break;
                        case 7:
                            email = (Barcode.Email) C2HF.A04(parcel, Barcode.Email.CREATOR, i53);
                            break;
                        case '\b':
                            phone = (Barcode.Phone) C2HF.A04(parcel, Barcode.Phone.CREATOR, i53);
                            break;
                        case '\t':
                            sms = (Barcode.Sms) C2HF.A04(parcel, Barcode.Sms.CREATOR, i53);
                            break;
                        case '\n':
                            wiFi = (Barcode.WiFi) C2HF.A04(parcel, Barcode.WiFi.CREATOR, i53);
                            break;
                        case 11:
                            urlBookmark = (Barcode.UrlBookmark) C2HF.A04(parcel, Barcode.UrlBookmark.CREATOR, i53);
                            break;
                        case '\f':
                            geoPoint = (Barcode.GeoPoint) C2HF.A04(parcel, Barcode.GeoPoint.CREATOR, i53);
                            break;
                        case '\r':
                            calendarEvent = (Barcode.CalendarEvent) C2HF.A04(parcel, Barcode.CalendarEvent.CREATOR, i53);
                            break;
                        case 14:
                            contactInfo = (Barcode.ContactInfo) C2HF.A04(parcel, Barcode.ContactInfo.CREATOR, i53);
                            break;
                        case 15:
                            driverLicense = (Barcode.DriverLicense) C2HF.A04(parcel, Barcode.DriverLicense.CREATOR, i53);
                            break;
                        case 16:
                            bArrA0F17 = C2HF.A0F(parcel, i53);
                            break;
                        case 17:
                            zA0E19 = C2HF.A0E(parcel, i53);
                            break;
                        default:
                            C2HF.A09(parcel, i53);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0053);
                zzmVar = new Barcode();
                zzmVar.A00 = iA0142;
                zzmVar.A0C = strA0520;
                zzmVar.A0E = bArrA0F17;
                zzmVar.A0B = strA0521;
                zzmVar.A01 = iA0143;
                zzmVar.A0F = pointArr;
                zzmVar.A0D = zA0E19;
                zzmVar.A05 = email;
                zzmVar.A07 = phone;
                zzmVar.A08 = sms;
                zzmVar.A0A = wiFi;
                zzmVar.A09 = urlBookmark;
                zzmVar.A06 = geoPoint;
                zzmVar.A02 = calendarEvent;
                zzmVar.A03 = contactInfo;
                zzmVar.A04 = driverLicense;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                int iA0054 = C2HF.A00(parcel);
                String strA0522 = null;
                int iA0144 = 0;
                int iA0145 = 0;
                int iA0146 = 0;
                int iA0147 = 0;
                int iA0148 = 0;
                int iA0149 = 0;
                boolean zA0E20 = false;
                while (parcel.dataPosition() < iA0054) {
                    int i54 = parcel.readInt();
                    switch ((char) i54) {
                        case 2:
                            iA0144 = AbstractC44813L6s.A01(parcel, i54);
                            break;
                        case 3:
                            iA0145 = AbstractC44813L6s.A01(parcel, i54);
                            break;
                        case 4:
                            iA0146 = AbstractC44813L6s.A01(parcel, i54);
                            break;
                        case 5:
                            iA0147 = AbstractC44813L6s.A01(parcel, i54);
                            break;
                        case 6:
                            iA0148 = AbstractC44813L6s.A01(parcel, i54);
                            break;
                        case 7:
                            iA0149 = AbstractC44813L6s.A01(parcel, i54);
                            break;
                        case '\b':
                            zA0E20 = C2HF.A0E(parcel, i54);
                            break;
                        case '\t':
                            strA0522 = C2HF.A05(parcel, i54);
                            break;
                        default:
                            C2HF.A09(parcel, i54);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0054);
                zzmVar = new Barcode.CalendarDateTime();
                zzmVar.A05 = iA0144;
                zzmVar.A03 = iA0145;
                zzmVar.A00 = iA0146;
                zzmVar.A01 = iA0147;
                zzmVar.A02 = iA0148;
                zzmVar.A04 = iA0149;
                zzmVar.A07 = zA0E20;
                zzmVar.A06 = strA0522;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                int iA0055 = C2HF.A00(parcel);
                Barcode.PersonName personName = null;
                String strA0523 = null;
                String strA0524 = null;
                Barcode.Phone[] phoneArr = null;
                Barcode.Email[] emailArr = null;
                String[] strArrA0H3 = null;
                Barcode.Address[] addressArr = null;
                while (parcel.dataPosition() < iA0055) {
                    int i55 = parcel.readInt();
                    switch ((char) i55) {
                        case 2:
                            personName = (Barcode.PersonName) C2HF.A04(parcel, Barcode.PersonName.CREATOR, i55);
                            break;
                        case 3:
                            strA0523 = C2HF.A05(parcel, i55);
                            break;
                        case 4:
                            strA0524 = C2HF.A05(parcel, i55);
                            break;
                        case 5:
                            phoneArr = (Barcode.Phone[]) C2HF.A0G(parcel, Barcode.Phone.CREATOR, i55);
                            break;
                        case 6:
                            emailArr = (Barcode.Email[]) C2HF.A0G(parcel, Barcode.Email.CREATOR, i55);
                            break;
                        case 7:
                            strArrA0H3 = C2HF.A0H(parcel, i55);
                            break;
                        case '\b':
                            addressArr = (Barcode.Address[]) C2HF.A0G(parcel, Barcode.Address.CREATOR, i55);
                            break;
                        default:
                            C2HF.A09(parcel, i55);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0055);
                zzmVar = new Barcode.ContactInfo();
                zzmVar.A00 = personName;
                zzmVar.A01 = strA0523;
                zzmVar.A02 = strA0524;
                zzmVar.A05 = phoneArr;
                zzmVar.A04 = emailArr;
                zzmVar.A06 = strArrA0H3;
                zzmVar.A03 = addressArr;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                int iA0056 = C2HF.A00(parcel);
                String strA0525 = null;
                String strA0526 = null;
                String strA0527 = null;
                String strA0528 = null;
                String strA0529 = null;
                Barcode.CalendarDateTime calendarDateTime = null;
                Barcode.CalendarDateTime calendarDateTime2 = null;
                while (parcel.dataPosition() < iA0056) {
                    int i56 = parcel.readInt();
                    switch ((char) i56) {
                        case 2:
                            strA0525 = C2HF.A05(parcel, i56);
                            break;
                        case 3:
                            strA0526 = C2HF.A05(parcel, i56);
                            break;
                        case 4:
                            strA0527 = C2HF.A05(parcel, i56);
                            break;
                        case 5:
                            strA0528 = C2HF.A05(parcel, i56);
                            break;
                        case 6:
                            strA0529 = C2HF.A05(parcel, i56);
                            break;
                        case 7:
                            calendarDateTime = (Barcode.CalendarDateTime) C2HF.A04(parcel, Barcode.CalendarDateTime.CREATOR, i56);
                            break;
                        case '\b':
                            calendarDateTime2 = (Barcode.CalendarDateTime) C2HF.A04(parcel, Barcode.CalendarDateTime.CREATOR, i56);
                            break;
                        default:
                            C2HF.A09(parcel, i56);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0056);
                zzmVar = new Barcode.CalendarEvent();
                zzmVar.A06 = strA0525;
                zzmVar.A02 = strA0526;
                zzmVar.A03 = strA0527;
                zzmVar.A04 = strA0528;
                zzmVar.A05 = strA0529;
                zzmVar.A01 = calendarDateTime;
                zzmVar.A00 = calendarDateTime2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                int iA0057 = C2HF.A00(parcel);
                int iA0150 = 0;
                String strA0530 = null;
                String strA0531 = null;
                String strA0j5 = null;
                while (parcel.dataPosition() < iA0057) {
                    int i57 = parcel.readInt();
                    char c35 = (char) i57;
                    if (c35 == 2) {
                        iA0150 = AbstractC44813L6s.A01(parcel, i57);
                    } else if (c35 == 3) {
                        strA0530 = C2HF.A05(parcel, i57);
                    } else if (c35 != 4) {
                        strA0j5 = AbstractC44814L6t.A0j(parcel, strA0j5, c35, 5, i57);
                    } else {
                        strA0531 = C2HF.A05(parcel, i57);
                    }
                }
                C2HF.A08(parcel, iA0057);
                zzmVar = new Barcode.Email();
                zzmVar.A00 = iA0150;
                zzmVar.A01 = strA0530;
                zzmVar.A03 = strA0531;
                zzmVar.A02 = strA0j5;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                int iA0058 = C2HF.A00(parcel);
                String strA0532 = null;
                String strA0533 = null;
                String strA0534 = null;
                String strA0535 = null;
                String strA0536 = null;
                String strA0537 = null;
                String strA0538 = null;
                String strA0539 = null;
                String strA0540 = null;
                String strA0541 = null;
                String strA0542 = null;
                String strA0543 = null;
                String strA0544 = null;
                String strA0545 = null;
                while (parcel.dataPosition() < iA0058) {
                    int i58 = parcel.readInt();
                    switch ((char) i58) {
                        case 2:
                            strA0532 = C2HF.A05(parcel, i58);
                            break;
                        case 3:
                            strA0533 = C2HF.A05(parcel, i58);
                            break;
                        case 4:
                            strA0534 = C2HF.A05(parcel, i58);
                            break;
                        case 5:
                            strA0535 = C2HF.A05(parcel, i58);
                            break;
                        case 6:
                            strA0536 = C2HF.A05(parcel, i58);
                            break;
                        case 7:
                            strA0537 = C2HF.A05(parcel, i58);
                            break;
                        case '\b':
                            strA0538 = C2HF.A05(parcel, i58);
                            break;
                        case '\t':
                            strA0539 = C2HF.A05(parcel, i58);
                            break;
                        case '\n':
                            strA0540 = C2HF.A05(parcel, i58);
                            break;
                        case 11:
                            strA0541 = C2HF.A05(parcel, i58);
                            break;
                        case '\f':
                            strA0542 = C2HF.A05(parcel, i58);
                            break;
                        case '\r':
                            strA0543 = C2HF.A05(parcel, i58);
                            break;
                        case 14:
                            strA0544 = C2HF.A05(parcel, i58);
                            break;
                        case 15:
                            strA0545 = C2HF.A05(parcel, i58);
                            break;
                        default:
                            C2HF.A09(parcel, i58);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0058);
                zzmVar = new Barcode.DriverLicense();
                zzmVar.A05 = strA0532;
                zzmVar.A07 = strA0533;
                zzmVar.A0D = strA0534;
                zzmVar.A0B = strA0535;
                zzmVar.A08 = strA0536;
                zzmVar.A02 = strA0537;
                zzmVar.A00 = strA0538;
                zzmVar.A01 = strA0539;
                zzmVar.A03 = strA0540;
                zzmVar.A0C = strA0541;
                zzmVar.A09 = strA0542;
                zzmVar.A06 = strA0543;
                zzmVar.A04 = strA0544;
                zzmVar.A0A = strA0545;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                int iA0059 = C2HF.A00(parcel);
                String strA0546 = null;
                String strA0547 = null;
                String strA0548 = null;
                String strA0549 = null;
                String strA0550 = null;
                String strA0551 = null;
                String strA0552 = null;
                while (parcel.dataPosition() < iA0059) {
                    int i59 = parcel.readInt();
                    switch ((char) i59) {
                        case 2:
                            strA0546 = C2HF.A05(parcel, i59);
                            break;
                        case 3:
                            strA0547 = C2HF.A05(parcel, i59);
                            break;
                        case 4:
                            strA0548 = C2HF.A05(parcel, i59);
                            break;
                        case 5:
                            strA0549 = C2HF.A05(parcel, i59);
                            break;
                        case 6:
                            strA0550 = C2HF.A05(parcel, i59);
                            break;
                        case 7:
                            strA0551 = C2HF.A05(parcel, i59);
                            break;
                        case '\b':
                            strA0552 = C2HF.A05(parcel, i59);
                            break;
                        default:
                            C2HF.A09(parcel, i59);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0059);
                zzmVar = new Barcode.PersonName();
                zzmVar.A01 = strA0546;
                zzmVar.A05 = strA0547;
                zzmVar.A04 = strA0548;
                zzmVar.A00 = strA0549;
                zzmVar.A03 = strA0550;
                zzmVar.A02 = strA0551;
                zzmVar.A06 = strA0552;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                int iA0060 = C2HF.A00(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < iA0060) {
                    int i60 = parcel.readInt();
                    char c36 = (char) i60;
                    if (c36 == 2) {
                        C2HF.A0B(parcel, i60);
                        d = parcel.readDouble();
                    } else if (c36 != 3) {
                        C2HF.A09(parcel, i60);
                    } else {
                        C2HF.A0B(parcel, i60);
                        d2 = parcel.readDouble();
                    }
                }
                C2HF.A08(parcel, iA0060);
                zzmVar = new Barcode.GeoPoint();
                zzmVar.A00 = d;
                zzmVar.A01 = d2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                int iA0061 = C2HF.A00(parcel);
                String strA0553 = null;
                String strA0j6 = null;
                while (parcel.dataPosition() < iA0061) {
                    int i61 = parcel.readInt();
                    char c37 = (char) i61;
                    if (c37 != 2) {
                        strA0j6 = AbstractC44814L6t.A0j(parcel, strA0j6, c37, 3, i61);
                    } else {
                        strA0553 = C2HF.A05(parcel, i61);
                    }
                }
                C2HF.A08(parcel, iA0061);
                zzmVar = new Barcode.Sms();
                zzmVar.A00 = strA0553;
                zzmVar.A01 = strA0j6;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                int iA0062 = C2HF.A00(parcel);
                int iA0151 = 0;
                String strA0j7 = null;
                while (parcel.dataPosition() < iA0062) {
                    int i62 = parcel.readInt();
                    char c38 = (char) i62;
                    if (c38 != 2) {
                        strA0j7 = AbstractC44814L6t.A0j(parcel, strA0j7, c38, 3, i62);
                    } else {
                        iA0151 = AbstractC44813L6s.A01(parcel, i62);
                    }
                }
                C2HF.A08(parcel, iA0062);
                zzmVar = new Barcode.Phone();
                zzmVar.A00 = iA0151;
                zzmVar.A01 = strA0j7;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                int iA0063 = C2HF.A00(parcel);
                String strA0554 = null;
                String strA0555 = null;
                int iA0152 = 0;
                while (parcel.dataPosition() < iA0063) {
                    int i63 = parcel.readInt();
                    char c39 = (char) i63;
                    if (c39 == 2) {
                        strA0554 = C2HF.A05(parcel, i63);
                    } else if (c39 == 3) {
                        strA0555 = C2HF.A05(parcel, i63);
                    } else if (c39 != 4) {
                        C2HF.A09(parcel, i63);
                    } else {
                        iA0152 = AbstractC44814L6t.A01(parcel, i63);
                    }
                }
                C2HF.A08(parcel, iA0063);
                zzmVar = new Barcode.WiFi();
                zzmVar.A02 = strA0554;
                zzmVar.A01 = strA0555;
                zzmVar.A00 = iA0152;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                int iA0064 = C2HF.A00(parcel);
                String strA0556 = null;
                String strA0j8 = null;
                while (parcel.dataPosition() < iA0064) {
                    int i64 = parcel.readInt();
                    char c40 = (char) i64;
                    if (c40 != 2) {
                        strA0j8 = AbstractC44814L6t.A0j(parcel, strA0j8, c40, 3, i64);
                    } else {
                        strA0556 = C2HF.A05(parcel, i64);
                    }
                }
                C2HF.A08(parcel, iA0064);
                zzmVar = new Barcode.UrlBookmark();
                zzmVar.A00 = strA0556;
                zzmVar.A01 = strA0j8;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                int iA0065 = C2HF.A00(parcel);
                PointF[] pointFArr = null;
                int iA0153 = 0;
                while (parcel.dataPosition() < iA0065) {
                    int i65 = parcel.readInt();
                    char c41 = (char) i65;
                    if (c41 == 2) {
                        pointFArr = (PointF[]) C2HF.A0G(parcel, PointF.CREATOR, i65);
                    } else if (c41 != 3) {
                        C2HF.A09(parcel, i65);
                    } else {
                        iA0153 = AbstractC44813L6s.A01(parcel, i65);
                    }
                }
                C2HF.A08(parcel, iA0065);
                com.google.android.gms.vision.face.internal.client.zza zzaVar2 = new com.google.android.gms.vision.face.internal.client.zza();
                zzaVar2.A01 = pointFArr;
                zzaVar2.A00 = iA0153;
                zzmVar = zzaVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                int iA0066 = C2HF.A00(parcel);
                LandmarkParcel[] landmarkParcelArr = null;
                com.google.android.gms.vision.face.internal.client.zza[] zzaVarArr = null;
                int iA0154 = 0;
                int iA0155 = 0;
                float fA004 = 0.0f;
                float fA005 = 0.0f;
                float fA006 = 0.0f;
                float fA007 = 0.0f;
                float fA008 = Float.MAX_VALUE;
                float fA009 = Float.MAX_VALUE;
                float fA0010 = Float.MAX_VALUE;
                float fA0011 = 0.0f;
                float fA0012 = 0.0f;
                float fA0013 = 0.0f;
                float fA0014 = -1.0f;
                while (parcel.dataPosition() < iA0066) {
                    int i66 = parcel.readInt();
                    switch ((char) i66) {
                        case 1:
                            iA0154 = AbstractC44813L6s.A01(parcel, i66);
                            break;
                        case 2:
                            iA0155 = AbstractC44813L6s.A01(parcel, i66);
                            break;
                        case 3:
                            fA004 = A00(parcel, i66);
                            break;
                        case 4:
                            fA005 = A00(parcel, i66);
                            break;
                        case 5:
                            fA006 = A00(parcel, i66);
                            break;
                        case 6:
                            fA007 = A00(parcel, i66);
                            break;
                        case 7:
                            fA008 = A00(parcel, i66);
                            break;
                        case '\b':
                            fA009 = A00(parcel, i66);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) C2HF.A0G(parcel, LandmarkParcel.CREATOR, i66);
                            break;
                        case '\n':
                            fA0011 = A00(parcel, i66);
                            break;
                        case 11:
                            fA0012 = A00(parcel, i66);
                            break;
                        case '\f':
                            fA0013 = A00(parcel, i66);
                            break;
                        case '\r':
                            zzaVarArr = (com.google.android.gms.vision.face.internal.client.zza[]) C2HF.A0G(parcel, com.google.android.gms.vision.face.internal.client.zza.CREATOR, i66);
                            break;
                        case 14:
                            fA0010 = A00(parcel, i66);
                            break;
                        case 15:
                            fA0014 = A00(parcel, i66);
                            break;
                        default:
                            C2HF.A09(parcel, i66);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0066);
                FaceParcel faceParcel = new FaceParcel();
                faceParcel.A0C = iA0154;
                faceParcel.A0B = iA0155;
                faceParcel.A00 = fA004;
                faceParcel.A01 = fA005;
                faceParcel.A02 = fA006;
                faceParcel.A03 = fA007;
                faceParcel.A04 = fA008;
                faceParcel.A05 = fA009;
                faceParcel.A06 = fA0010;
                faceParcel.A0D = landmarkParcelArr;
                faceParcel.A07 = fA0011;
                faceParcel.A08 = fA0012;
                faceParcel.A09 = fA0013;
                faceParcel.A0E = zzaVarArr;
                faceParcel.A0A = fA0014;
                zzmVar = faceParcel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                int iA0067 = C2HF.A00(parcel);
                int iA0156 = 0;
                int iA0157 = 0;
                float fA0015 = 0.0f;
                float f2 = 0.0f;
                while (parcel.dataPosition() < iA0067) {
                    int i67 = parcel.readInt();
                    char c42 = (char) i67;
                    if (c42 == 1) {
                        iA0156 = AbstractC44813L6s.A01(parcel, i67);
                    } else if (c42 == 2) {
                        fA0015 = A00(parcel, i67);
                    } else if (c42 == 3) {
                        C2HF.A0D(parcel, i67, 4);
                        f2 = parcel.readFloat();
                    } else if (c42 != 4) {
                        C2HF.A09(parcel, i67);
                    } else {
                        iA0157 = AbstractC44814L6t.A01(parcel, i67);
                    }
                }
                C2HF.A08(parcel, iA0067);
                zzmVar = new LandmarkParcel(iA0156, fA0015, f2, iA0157);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                int iA0068 = C2HF.A00(parcel);
                String strA0557 = null;
                ArrayList arrayListA0712 = null;
                while (parcel.dataPosition() < iA0068) {
                    int i68 = parcel.readInt();
                    char c43 = (char) i68;
                    if (c43 == 2) {
                        strA0557 = C2HF.A05(parcel, i68);
                    } else if (c43 != 3) {
                        C2HF.A09(parcel, i68);
                    } else {
                        arrayListA0712 = C2HF.A07(parcel, zzhg.CREATOR, i68);
                    }
                }
                C2HF.A08(parcel, iA0068);
                zzas zzasVar = new zzas();
                zzasVar.A00 = strA0557;
                zzasVar.A01 = arrayListA0712;
                C1ZW.A02(strA0557);
                C1ZW.A02(arrayListA0712);
                zzmVar = zzasVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                int iA0069 = C2HF.A00(parcel);
                int iA0158 = 0;
                zzbu zzbuVar = null;
                int iA0159 = 0;
                int iA0160 = 0;
                while (parcel.dataPosition() < iA0069) {
                    int i69 = parcel.readInt();
                    char c44 = (char) i69;
                    if (c44 == 2) {
                        zzbuVar = (zzbu) C2HF.A04(parcel, zzbu.CREATOR, i69);
                    } else if (c44 == 3) {
                        iA0158 = AbstractC44814L6t.A01(parcel, i69);
                    } else if (c44 == 4) {
                        iA0159 = AbstractC44814L6t.A01(parcel, i69);
                    } else if (c44 != 5) {
                        C2HF.A09(parcel, i69);
                    } else {
                        iA0160 = AbstractC44814L6t.A01(parcel, i69);
                    }
                }
                C2HF.A08(parcel, iA0069);
                zzbj zzbjVar = new zzbj();
                zzbjVar.A03 = zzbuVar;
                zzbjVar.A00 = iA0158;
                zzbjVar.A01 = iA0159;
                zzbjVar.A02 = iA0160;
                zzmVar = zzbjVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                int iA0070 = C2HF.A00(parcel);
                String strA0558 = null;
                String strA0559 = null;
                String strA0j9 = null;
                while (parcel.dataPosition() < iA0070) {
                    int i70 = parcel.readInt();
                    char c45 = (char) i70;
                    if (c45 == 2) {
                        strA0558 = C2HF.A05(parcel, i70);
                    } else if (c45 != 3) {
                        strA0j9 = AbstractC44814L6t.A0j(parcel, strA0j9, c45, 4, i70);
                    } else {
                        strA0559 = C2HF.A05(parcel, i70);
                    }
                }
                C2HF.A08(parcel, iA0070);
                zzbu zzbuVar2 = new zzbu();
                C1ZW.A02(strA0558);
                zzbuVar2.A00 = strA0558;
                C1ZW.A02(strA0559);
                zzbuVar2.A01 = strA0559;
                C1ZW.A02(strA0j9);
                zzbuVar2.A02 = strA0j9;
                zzmVar = zzbuVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                int iA0071 = C2HF.A00(parcel);
                boolean zA1T4 = false;
                String strA0560 = null;
                while (parcel.dataPosition() < iA0071) {
                    int i71 = parcel.readInt();
                    char c46 = (char) i71;
                    if (c46 != 1) {
                        zA1T4 = AbstractC44814L6t.A1T(parcel, c46, 2, i71, zA1T4);
                    } else {
                        strA0560 = C2HF.A05(parcel, i71);
                    }
                }
                C2HF.A08(parcel, iA0071);
                zzb zzbVar = new zzb();
                zzbVar.A00 = strA0560;
                zzbVar.A01 = zA1T4;
                zzmVar = zzbVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                int iA0072 = C2HF.A00(parcel);
                String strA0g7 = null;
                int iA0161 = 0;
                while (parcel.dataPosition() < iA0072) {
                    int i72 = parcel.readInt();
                    char c47 = (char) i72;
                    if (c47 != 1) {
                        strA0g7 = AbstractC44815L6u.A0g(parcel, strA0g7, c47, i72);
                    } else {
                        iA0161 = AbstractC44813L6s.A01(parcel, i72);
                    }
                }
                C2HF.A08(parcel, iA0072);
                zzcj zzcjVar = new zzcj();
                zzcjVar.A00 = iA0161;
                zzcjVar.A01 = strA0g7;
                zzmVar = zzcjVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                int iA0073 = C2HF.A00(parcel);
                ArrayList arrayListA0713 = null;
                int iA0162 = 0;
                boolean zA0E21 = false;
                boolean zA0E22 = false;
                boolean zA0E23 = false;
                boolean zA0E24 = false;
                while (parcel.dataPosition() < iA0073) {
                    int i73 = parcel.readInt();
                    switch ((char) i73) {
                        case 1:
                            iA0162 = AbstractC44813L6s.A01(parcel, i73);
                            break;
                        case 2:
                            zA0E21 = C2HF.A0E(parcel, i73);
                            break;
                        case 3:
                            zA0E22 = C2HF.A0E(parcel, i73);
                            break;
                        case 4:
                            zA0E23 = C2HF.A0E(parcel, i73);
                            break;
                        case 5:
                            zA0E24 = C2HF.A0E(parcel, i73);
                            break;
                        case 6:
                            arrayListA0713 = C2HF.A07(parcel, zzb.CREATOR, i73);
                            break;
                        default:
                            C2HF.A09(parcel, i73);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0073);
                zzcl zzclVar = new zzcl();
                zzclVar.A00 = iA0162;
                zzclVar.A02 = zA0E21;
                zzclVar.A03 = zA0E22;
                zzclVar.A04 = zA0E23;
                zzclVar.A05 = zA0E24;
                zzclVar.A01 = arrayListA0713;
                zzmVar = zzclVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                int iA0074 = C2HF.A00(parcel);
                String strA0561 = null;
                byte[] bArrA0F18 = null;
                String strA0j10 = null;
                int iA0163 = 0;
                while (parcel.dataPosition() < iA0074) {
                    int i74 = parcel.readInt();
                    char c48 = (char) i74;
                    if (c48 == 2) {
                        iA0163 = AbstractC44813L6s.A01(parcel, i74);
                    } else if (c48 == 3) {
                        strA0561 = C2HF.A05(parcel, i74);
                    } else if (c48 != 4) {
                        strA0j10 = AbstractC44814L6t.A0j(parcel, strA0j10, c48, 5, i74);
                    } else {
                        bArrA0F18 = C2HF.A0F(parcel, i74);
                    }
                }
                C2HF.A08(parcel, iA0074);
                zzgp zzgpVar = new zzgp();
                zzgpVar.A00 = iA0163;
                zzgpVar.A01 = strA0561;
                zzgpVar.A03 = bArrA0F18;
                zzgpVar.A02 = strA0j10;
                zzmVar = zzgpVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                int iA0075 = C2HF.A00(parcel);
                String strA0562 = null;
                DataHolder dataHolder2 = null;
                while (parcel.dataPosition() < iA0075) {
                    int i75 = parcel.readInt();
                    char c49 = (char) i75;
                    if (c49 == 1) {
                        strA0562 = C2HF.A05(parcel, i75);
                    } else if (c49 != 2) {
                        C2HF.A09(parcel, i75);
                    } else {
                        dataHolder2 = (DataHolder) C2HF.A04(parcel, DataHolder.CREATOR, i75);
                    }
                }
                C2HF.A08(parcel, iA0075);
                zzhf zzhfVar = new zzhf();
                zzhfVar.A01 = strA0562;
                zzhfVar.A00 = dataHolder2;
                zzmVar = zzhfVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                int iA0076 = C2HF.A00(parcel);
                int iA0164 = 0;
                String strA0563 = null;
                String strA0564 = null;
                boolean zA1T5 = false;
                while (parcel.dataPosition() < iA0076) {
                    int i76 = parcel.readInt();
                    char c50 = (char) i76;
                    if (c50 == 2) {
                        strA0563 = C2HF.A05(parcel, i76);
                    } else if (c50 == 3) {
                        strA0564 = C2HF.A05(parcel, i76);
                    } else if (c50 != 4) {
                        zA1T5 = AbstractC44814L6t.A1T(parcel, c50, 5, i76, zA1T5);
                    } else {
                        iA0164 = AbstractC44814L6t.A01(parcel, i76);
                    }
                }
                C2HF.A08(parcel, iA0076);
                zzhg zzhgVar = new zzhg();
                zzhgVar.A01 = strA0563;
                zzhgVar.A02 = strA0564;
                zzhgVar.A00 = iA0164;
                zzhgVar.A03 = zA1T5;
                zzmVar = zzhgVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                int iA0077 = C2HF.A00(parcel);
                String strA0j11 = null;
                while (parcel.dataPosition() < iA0077) {
                    int i77 = parcel.readInt();
                    strA0j11 = AbstractC44814L6t.A0j(parcel, strA0j11, (char) i77, 1, i77);
                }
                C2HF.A08(parcel, iA0077);
                zzhu zzhuVar = new zzhu();
                zzhuVar.A00 = strA0j11;
                zzmVar = zzhuVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                int iA0078 = C2HF.A00(parcel);
                String strA0j12 = null;
                byte bA01 = 0;
                byte bA012 = 0;
                while (parcel.dataPosition() < iA0078) {
                    int i78 = parcel.readInt();
                    char c51 = (char) i78;
                    if (c51 == 2) {
                        bA01 = (byte) AbstractC44813L6s.A01(parcel, i78);
                    } else if (c51 != 3) {
                        strA0j12 = AbstractC44814L6t.A0j(parcel, strA0j12, c51, 4, i78);
                    } else {
                        bA012 = (byte) AbstractC44813L6s.A01(parcel, i78);
                    }
                }
                C2HF.A08(parcel, iA0078);
                com.google.android.gms.wearable.internal.zzk zzkVar = new com.google.android.gms.wearable.internal.zzk();
                zzkVar.A00 = bA01;
                zzkVar.A01 = bA012;
                zzkVar.A02 = strA0j12;
                zzmVar = zzkVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                int iA0079 = C2HF.A00(parcel);
                String strA0565 = null;
                String strA0566 = null;
                String strA0567 = null;
                String strA0568 = null;
                String strA0569 = null;
                String strA0570 = null;
                String strA0571 = null;
                int iA0165 = 0;
                byte bA013 = 0;
                byte bA014 = 0;
                byte bA015 = 0;
                byte bA016 = 0;
                while (parcel.dataPosition() < iA0079) {
                    int i79 = parcel.readInt();
                    switch ((char) i79) {
                        case 2:
                            iA0165 = AbstractC44813L6s.A01(parcel, i79);
                            break;
                        case 3:
                            strA0565 = C2HF.A05(parcel, i79);
                            break;
                        case 4:
                            strA0566 = C2HF.A05(parcel, i79);
                            break;
                        case 5:
                            strA0567 = C2HF.A05(parcel, i79);
                            break;
                        case 6:
                            strA0568 = C2HF.A05(parcel, i79);
                            break;
                        case 7:
                            strA0569 = C2HF.A05(parcel, i79);
                            break;
                        case '\b':
                            strA0570 = C2HF.A05(parcel, i79);
                            break;
                        case '\t':
                            bA013 = (byte) AbstractC44813L6s.A01(parcel, i79);
                            break;
                        case '\n':
                            bA014 = (byte) AbstractC44813L6s.A01(parcel, i79);
                            break;
                        case 11:
                            bA015 = (byte) AbstractC44813L6s.A01(parcel, i79);
                            break;
                        case '\f':
                            bA016 = (byte) AbstractC44813L6s.A01(parcel, i79);
                            break;
                        case '\r':
                            strA0571 = C2HF.A05(parcel, i79);
                            break;
                        default:
                            C2HF.A09(parcel, i79);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0079);
                com.google.android.gms.wearable.internal.zzn zznVar = new com.google.android.gms.wearable.internal.zzn();
                zznVar.A04 = iA0165;
                zznVar.A05 = strA0565;
                zznVar.A06 = strA0566;
                zznVar.A07 = strA0567;
                zznVar.A08 = strA0568;
                zznVar.A09 = strA0569;
                zznVar.A0A = strA0570;
                zznVar.A00 = bA013;
                zznVar.A01 = bA014;
                zznVar.A02 = bA015;
                zznVar.A03 = bA016;
                zznVar.A0B = strA0571;
                zzmVar = zznVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                zzmVar = new CalendarConstraints((CalendarConstraints.DateValidator) C18O.A07(parcel, CalendarConstraints.DateValidator.class), (Month) C18O.A07(parcel, Month.class), (Month) C18O.A07(parcel, Month.class), (Month) C18O.A07(parcel, Month.class));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                ArrayList arrayListA0p = C18O.A0p(parcel, CalendarConstraints.DateValidator.class);
                int i80 = parcel.readInt();
                InterfaceC44478KxK interfaceC44478KxK = (i80 == 2 || i80 != 1) ? CompositeDateValidator.A02 : CompositeDateValidator.A03;
                C06D.A02(arrayListA0p);
                CompositeDateValidator compositeDateValidator = new CompositeDateValidator();
                compositeDateValidator.A01 = arrayListA0p;
                compositeDateValidator.A00 = interfaceC44478KxK;
                zzmVar = compositeDateValidator;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                long j = parcel.readLong();
                DateValidatorPointBackward dateValidatorPointBackward = new DateValidatorPointBackward();
                dateValidatorPointBackward.A00 = j;
                zzmVar = dateValidatorPointBackward;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                long j2 = parcel.readLong();
                DateValidatorPointForward dateValidatorPointForward = new DateValidatorPointForward();
                dateValidatorPointForward.A00 = j2;
                zzmVar = dateValidatorPointForward;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                zzmVar = Month.A00(parcel.readInt(), parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                zzmVar = new SingleDateSelector();
                zzmVar.A00 = (Long) AbstractC93744aC.A0d(parcel, Long.class);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                PendingIntent pendingIntent3 = (PendingIntent) C18O.A07(parcel, ReviewInfo.class);
                boolean zA1S = C18P.A1S(parcel);
                com.google.android.play.core.review.zza zzaVar3 = new com.google.android.play.core.review.zza();
                if (pendingIntent3 == null) {
                    throw AnonymousClass001.A0R("Null pendingIntent");
                }
                zzaVar3.A00 = pendingIntent3;
                zzaVar3.A01 = zA1S;
                zzmVar = zzaVar3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    synchronized (AnonymousClass085.A00) {
                    }
                    return null;
                }
                zzmVar = new zzm();
                zzmVar.A00 = new Messenger(strongBinder);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                String strA15 = AbstractC165627oS.A15(parcel);
                int i81 = parcel.readInt();
                int i82 = parcel.readInt();
                int i83 = parcel.readInt();
                int i84 = parcel.readInt();
                LayoutTransform layoutTransform = (LayoutTransform) (parcel.readInt() == 0 ? null : LayoutTransform.CREATOR.createFromParcel(parcel));
                CropTransform cropTransform = (CropTransform) (parcel.readInt() == 0 ? null : CropTransform.CREATOR.createFromParcel(parcel));
                ColorAdjustments colorAdjustments = (ColorAdjustments) (parcel.readInt() == 0 ? null : ColorAdjustments.CREATOR.createFromParcel(parcel));
                HSLColorAdjustments hSLColorAdjustments = (HSLColorAdjustments) (parcel.readInt() == 0 ? null : HSLColorAdjustments.CREATOR.createFromParcel(parcel));
                float f3 = parcel.readFloat();
                String string = parcel.readString();
                String string2 = parcel.readString();
                Integer numA02 = A02(parcel);
                Integer numA022 = A02(parcel);
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                int i85 = parcel.readInt();
                Integer numA023 = A02(parcel);
                Float fA0R = parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel);
                RetouchFilterParams retouchFilterParams = (RetouchFilterParams) (parcel.readInt() == 0 ? null : RetouchFilterParams.CREATOR.createFromParcel(parcel));
                Integer numA024 = A02(parcel);
                float f4 = parcel.readFloat();
                boolean zA1S2 = C18P.A1S(parcel);
                boolean zA1S3 = C18P.A1S(parcel);
                Integer numA025 = A02(parcel);
                Integer numA026 = A02(parcel);
                boolean zA1S4 = C18P.A1S(parcel);
                ImmutableList immutableList = (ImmutableList) parcel.readSerializable();
                ImmutableList immutableList2 = (ImmutableList) parcel.readSerializable();
                ImmutableList immutableList3 = (ImmutableList) parcel.readSerializable();
                ImmutableList immutableList4 = (ImmutableList) parcel.readSerializable();
                float f5 = parcel.readFloat();
                ClipsMask clipsMask = (ClipsMask) (parcel.readInt() == 0 ? null : ClipsMask.CREATOR.createFromParcel(parcel));
                Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel));
                String string3 = parcel.readString();
                zzmVar = new ClipSegment.PhotoSegment(immutableList, immutableList2, immutableList3, immutableList4, clipsMask, colorAdjustments, cropTransform, hSLColorAdjustments, layoutTransform, retouchFilterParams, boolValueOf2, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null, fA0R, numA02, numA022, numA023, numA024, numA025, numA026, strA15, string, string2, string3, f3, f4, f5, i81, i82, i83, i84, i85, zA1N, zA1S2, zA1S3, zA1S4);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                String strA152 = AbstractC165627oS.A15(parcel);
                int i86 = parcel.readInt();
                int i87 = parcel.readInt();
                int i88 = parcel.readInt();
                LayoutTransform layoutTransform2 = (LayoutTransform) (parcel.readInt() == 0 ? null : LayoutTransform.CREATOR.createFromParcel(parcel));
                CropTransform cropTransform2 = (CropTransform) (parcel.readInt() == 0 ? null : CropTransform.CREATOR.createFromParcel(parcel));
                ColorAdjustments colorAdjustments2 = (ColorAdjustments) (parcel.readInt() == 0 ? null : ColorAdjustments.CREATOR.createFromParcel(parcel));
                HSLColorAdjustments hSLColorAdjustments2 = (HSLColorAdjustments) (parcel.readInt() == 0 ? null : HSLColorAdjustments.CREATOR.createFromParcel(parcel));
                ImmutableList immutableList5 = (ImmutableList) parcel.readSerializable();
                RetouchFilterParams retouchFilterParams2 = (RetouchFilterParams) (parcel.readInt() == 0 ? null : RetouchFilterParams.CREATOR.createFromParcel(parcel));
                long j3 = parcel.readLong();
                int i89 = parcel.readInt();
                int i90 = parcel.readInt();
                int i91 = parcel.readInt();
                float f6 = parcel.readFloat();
                float f7 = parcel.readFloat();
                boolean zA1S5 = C18P.A1S(parcel);
                boolean zA1S6 = C18P.A1S(parcel);
                float f8 = parcel.readFloat();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                Integer numA027 = A02(parcel);
                Integer numA028 = A02(parcel);
                boolean zA1S7 = C18P.A1S(parcel);
                int i92 = parcel.readInt();
                Integer numA029 = A02(parcel);
                Float fA0R2 = parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel);
                Integer numA0210 = A02(parcel);
                float f9 = parcel.readFloat();
                zzmVar = new ClipSegment.VideoSegment(immutableList5, (ImmutableList) parcel.readSerializable(), (ImmutableList) parcel.readSerializable(), (ImmutableList) parcel.readSerializable(), (ImmutableList) parcel.readSerializable(), (ClipsMask) (parcel.readInt() != 0 ? ClipsMask.CREATOR.createFromParcel(parcel) : null), colorAdjustments2, cropTransform2, hSLColorAdjustments2, layoutTransform2, retouchFilterParams2, (SubjectEffectData) (parcel.readInt() == 0 ? null : SubjectEffectData.CREATOR.createFromParcel(parcel)), (VoiceEnhanceParams) (parcel.readInt() == 0 ? null : VoiceEnhanceParams.CREATOR.createFromParcel(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel)), fA0R2, parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel), numA027, numA028, numA029, numA0210, A02(parcel), A02(parcel), strA152, string4, string5, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), f6, f7, f8, f9, parcel.readFloat(), i86, i87, i88, i89, i90, i91, i92, j3, zA1S5, zA1S6, zA1S7, C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                int iA0166 = ECI.A01(parcel);
                float f10 = parcel.readFloat();
                float f11 = parcel.readFloat();
                float f12 = parcel.readFloat();
                float f13 = parcel.readFloat();
                ClipsCropKeyframe clipsCropKeyframe = new ClipsCropKeyframe();
                clipsCropKeyframe.A04 = iA0166;
                clipsCropKeyframe.A00 = f10;
                clipsCropKeyframe.A01 = f11;
                clipsCropKeyframe.A02 = f12;
                clipsCropKeyframe.A03 = f13;
                zzmVar = clipsCropKeyframe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = ClipsMask.CREATOR;
                zzmVar = new ClipsMask(parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel), parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel), parcel.readInt() != 0 ? AbstractC44811L6q.A0R(parcel) : null, parcel.readString(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                zzmVar = new ClipsMaskKeyframe((ClipsMask) ClipsMask.CREATOR.createFromParcel(parcel), QTh.A00(parcel.readString()), ECI.A01(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                zzmVar = new ClipsOpacityKeyframe(QTh.A00(parcel.readString()), parcel.readFloat(), ECI.A01(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                zzmVar = new ClipsTransformKeyframe(QTh.A00(parcel.readString()), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), ECI.A01(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                C24750yX.A0G(parcel, 0);
                zzmVar = new ColorAdjustments(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                C24750yX.A0G(parcel, 0);
                float f14 = parcel.readFloat();
                float f15 = parcel.readFloat();
                float f16 = parcel.readFloat();
                float f17 = parcel.readFloat();
                float f18 = parcel.readFloat();
                CropTransform cropTransform3 = new CropTransform();
                cropTransform3.A03 = f14;
                cropTransform3.A01 = f15;
                cropTransform3.A04 = f16;
                cropTransform3.A02 = f17;
                cropTransform3.A00 = f18;
                zzmVar = cropTransform3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    @Deprecated
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f2814$t) {
            case 0:
                return new UserVerificationMethodExtension[i];
            case 1:
                return new UserVerificationRequirement[i];
            case 2:
                return new UvmEntries[i];
            case 3:
                return new UvmEntry[i];
            case 4:
                return new AuthenticationExtensionsClientOutputs[i];
            case 5:
                return new AuthenticationExtensions[i];
            case 6:
                return new AuthenticationExtensionsCredPropsOutputs[i];
            case 7:
                return new zzf[i];
            case 8:
                return new zzh[i];
            case 9:
                return new AuthenticatorAssertionResponse[i];
            case 10:
                return new AuthenticatorAttestationResponse[i];
            case 11:
                return new AuthenticatorErrorResponse[i];
            case 12:
                return new AuthenticatorSelectionCriteria[i];
            case 13:
                return new COSEAlgorithmIdentifier[i];
            case 14:
                return new zzq[i];
            case 15:
                return new zzs[i];
            case 16:
                return new zzu[i];
            case 17:
                return new ErrorCode[i];
            case 18:
                return new FidoAppIdExtension[i];
            case 19:
                return new zzbv[i];
            case 20:
                return new zzbk[i];
            case 21:
                return new zzee[i];
            case 22:
                return new zzeg[i];
            case 23:
                return new zzei[i];
            case 24:
                return new zze[i];
            case 25:
                return new zzl[i];
            case 26:
                return new zzd[i];
            case 27:
                return new com.google.android.gms.internal.mlkit_vision_text_common.zzf[i];
            case 28:
                return new com.google.android.gms.internal.mlkit_vision_text_common.zzl[i];
            case 29:
                return new zznl[i];
            case 30:
                return new zznr[i];
            case 31:
                return new zznt[i];
            case 32:
                return new zznv[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new zznx[i];
            case 34:
                return new zzn[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new zzp[i];
            case 36:
                return new zzr[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new zzk[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new com.google.android.gms.internal.vision.zzs[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new LastLocationRequest[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new LocationRequest[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new LocationResult[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new LocationSettingsRequest[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new LocationSettingsResult[i];
            case 44:
                return new LocationSettingsStates[i];
            case 45:
                return new zza[i];
            case 46:
                return new HarmfulAppsData[i];
            case 47:
                return new com.google.android.gms.safetynet.zzd[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new com.google.android.gms.safetynet.zzf[i];
            case 49:
                return new com.google.android.gms.safetynet.zzh[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new SafeBrowsingData[i];
            case 51:
                return new zaa[i];
            case 52:
                return new zag[i];
            case 53:
                return new zai[i];
            case 54:
                return new zak[i];
            case 55:
                return new Barcode.Address[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new Barcode[i];
            case 57:
                return new Barcode.CalendarDateTime[i];
            case 58:
                return new Barcode.ContactInfo[i];
            case 59:
                return new Barcode.CalendarEvent[i];
            case 60:
                return new Barcode.Email[i];
            case 61:
                return new Barcode.DriverLicense[i];
            case 62:
                return new Barcode.PersonName[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new Barcode.GeoPoint[i];
            case 64:
                return new Barcode.Sms[i];
            case 65:
                return new Barcode.Phone[i];
            case 66:
                return new Barcode.WiFi[i];
            case 67:
                return new Barcode.UrlBookmark[i];
            case 68:
                return new com.google.android.gms.vision.face.internal.client.zza[i];
            case 69:
                return new FaceParcel[i];
            case 70:
                return new LandmarkParcel[i];
            case 71:
                return new zzas[i];
            case 72:
                return new zzbj[i];
            case 73:
                return new zzbu[i];
            case 74:
                return new zzb[i];
            case 75:
                return new zzcj[i];
            case 76:
                return new zzcl[i];
            case 77:
                return new zzgp[i];
            case 78:
                return new zzhf[i];
            case 79:
                return new zzhg[i];
            case 80:
                return new zzhu[i];
            case 81:
                return new com.google.android.gms.wearable.internal.zzk[i];
            case 82:
                return new com.google.android.gms.wearable.internal.zzn[i];
            case 83:
                return new CalendarConstraints[i];
            case 84:
                return new CompositeDateValidator[i];
            case 85:
                return new DateValidatorPointBackward[i];
            case 86:
                return new DateValidatorPointForward[i];
            case 87:
                return new Month[i];
            case 88:
                return new SingleDateSelector[i];
            case 89:
                return new ReviewInfo[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new zzm[i];
            case 91:
                return new ClipSegment.PhotoSegment[i];
            case 92:
                return new ClipSegment.VideoSegment[i];
            case 93:
                return new ClipsCropKeyframe[i];
            case 94:
                return new ClipsMask[i];
            case 95:
                return new ClipsMaskKeyframe[i];
            case 96:
                return new ClipsOpacityKeyframe[i];
            case 97:
                return new ClipsTransformKeyframe[i];
            case 98:
                return new ColorAdjustments[i];
            case 99:
                return new CropTransform[i];
            default:
                return C18N.A1Z();
        }
    }
}
