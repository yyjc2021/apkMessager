package p000X;

import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.EffectAssetType;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public final class LBB {
    public VersionedCapability A00;
    public final int A01;
    public final ARAssetType A02;
    public final ARRequestAsset.CompressionMethod A03;
    public final EffectAssetType A04;
    public final C9ZA A05;
    public final Boolean A06;
    public final Boolean A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final MHO A0E;

    public LBB(ByteBuffer byteBuffer) throws IOException {
        String strA00;
        String strA002;
        EffectAssetType effectAssetTypeValueOf;
        VersionedCapability versionedCapabilityFromServerValue;
        MHO mhoValueOf;
        Integer num;
        int iRemaining = byteBuffer.remaining();
        String str = null;
        try {
            long j = byteBuffer.getLong();
            if (j != 7310021016723351138L) {
                throw AnonymousClass001.A0H(AbstractC10760Rg.A0W("Invalid data: ", j));
            }
            String strA003 = A00(byteBuffer);
            AnonymousClass066.A00(strA003);
            try {
                this.A09 = strA003;
                strA002 = A00(byteBuffer);
                try {
                    this.A0A = strA002;
                    this.A0B = A00(byteBuffer);
                    strA00 = A00(byteBuffer);
                    AnonymousClass066.A00(strA00);
                } catch (IllegalArgumentException | IllegalStateException | BufferUnderflowException e) {
                    e = e;
                    str = strA003;
                    strA00 = strA002;
                }
            } catch (IllegalArgumentException | IllegalStateException | BufferUnderflowException e2) {
                e = e2;
                str = strA003;
                strA00 = str;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(e.getMessage());
                sbA0k.append(" -- ByteBuffer size:");
                sbA0k.append(iRemaining);
                sbA0k.append(", effect id:");
                sbA0k.append(str);
                throw AnonymousClass001.A0H(C18P.A0n(", error string:", strA00, sbA0k));
            }
            try {
                ARAssetType aRAssetTypeValueOf = ARAssetType.valueOf(strA00);
                this.A02 = aRAssetTypeValueOf;
                String strA004 = A00(byteBuffer);
                int iOrdinal = aRAssetTypeValueOf.ordinal();
                if (iOrdinal == 0) {
                    effectAssetTypeValueOf = strA004 == null ? EffectAssetType.NORMAL_EFFECT : EffectAssetType.valueOf(strA004);
                    versionedCapabilityFromServerValue = null;
                    mhoValueOf = null;
                } else if (iOrdinal == 1) {
                    try {
                        String str2 = "AML_FACE_TRACKER";
                        if (strA004.equals("AML_FACE_TRACKER")) {
                            num = C0RG.A00;
                        } else if (strA004.equals("TARGET_RECOGNITION")) {
                            num = C0RG.A01;
                        } else if (strA004.equals("SEGMENTATION")) {
                            num = C0RG.A0C;
                        } else if (strA004.equals("HAIR_SEGMENTATION")) {
                            num = C0RG.A0N;
                        } else if (strA004.equals("HAND_TRACKING")) {
                            num = C0RG.A0Y;
                        } else if (strA004.equals("XRAY")) {
                            num = C0RG.A0j;
                        } else if (strA004.equals("M_SUGGESTIONS_CORE")) {
                            num = C0RG.A0u;
                        } else if (strA004.equals("FITTED_EXPRESSION_TRACKER")) {
                            num = C0RG.A15;
                        } else if (strA004.equals("GAZE_CORRECTION")) {
                            num = C0RG.A1G;
                        } else {
                            if (!strA004.equals("BI_BYTEDOC")) {
                                throw AnonymousClass001.A0L(strA004);
                            }
                            num = C0RG.A1O;
                        }
                        int iIntValue = num.intValue();
                        switch (iIntValue) {
                            case 0:
                                versionedCapabilityFromServerValue = VersionedCapability.Facetracker;
                                break;
                            case 1:
                            default:
                                switch (iIntValue) {
                                    case 0:
                                        break;
                                    case 1:
                                        str2 = "TARGET_RECOGNITION";
                                        break;
                                    case 2:
                                        str2 = "SEGMENTATION";
                                        break;
                                    case 3:
                                        str2 = "HAIR_SEGMENTATION";
                                        break;
                                    case 4:
                                        str2 = "HAND_TRACKING";
                                        break;
                                    case 5:
                                        str2 = "XRAY";
                                        break;
                                    case 6:
                                        str2 = "M_SUGGESTIONS_CORE";
                                        break;
                                    case 7:
                                        str2 = "FITTED_EXPRESSION_TRACKER";
                                        break;
                                    case 8:
                                        str2 = "GAZE_CORRECTION";
                                        break;
                                    default:
                                        str2 = "BI_BYTEDOC";
                                        break;
                                }
                                throw AbstractC10760Rg.A04("VersionedCapability is not set up for the given SupportAssetType:", str2);
                            case 2:
                                versionedCapabilityFromServerValue = VersionedCapability.Segmentation;
                                break;
                            case 3:
                                versionedCapabilityFromServerValue = VersionedCapability.HairSegmentation;
                                break;
                            case 4:
                                versionedCapabilityFromServerValue = VersionedCapability.HandTracker;
                                break;
                            case 5:
                                versionedCapabilityFromServerValue = VersionedCapability.XRay;
                                break;
                            case 6:
                                versionedCapabilityFromServerValue = VersionedCapability.MSuggestionsCore;
                                break;
                            case 7:
                                versionedCapabilityFromServerValue = VersionedCapability.FaceExpressionFitting;
                                break;
                            case 8:
                                versionedCapabilityFromServerValue = VersionedCapability.GazeCorrection;
                                break;
                            case 9:
                                versionedCapabilityFromServerValue = VersionedCapability.BiBytedoc;
                                break;
                        }
                    } catch (IllegalArgumentException unused) {
                        versionedCapabilityFromServerValue = VersionedCapability.fromServerValue(strA004);
                    }
                    mhoValueOf = null;
                    effectAssetTypeValueOf = null;
                } else {
                    if (iOrdinal != 2 && iOrdinal != 3) {
                        throw C18O.A0W("Illegal asset type: ", aRAssetTypeValueOf.toString());
                    }
                    mhoValueOf = strA004 == null ? null : MHO.valueOf(strA004);
                    versionedCapabilityFromServerValue = null;
                    effectAssetTypeValueOf = null;
                }
                this.A04 = effectAssetTypeValueOf;
                this.A00 = versionedCapabilityFromServerValue;
                this.A0E = mhoValueOf;
                strA002 = A00(byteBuffer);
                this.A0C = strA002;
                String strA005 = A00(byteBuffer);
                AnonymousClass066.A00(strA005);
                this.A03 = ARRequestAsset.CompressionMethod.valueOf(strA005);
                this.A01 = byteBuffer.getInt();
                if (byteBuffer.hasRemaining()) {
                    this.A08 = A00(byteBuffer);
                } else {
                    this.A08 = null;
                }
                if (byteBuffer.hasRemaining()) {
                    this.A07 = Boolean.valueOf(Boolean.parseBoolean(A00(byteBuffer)));
                } else {
                    this.A07 = false;
                }
                if (byteBuffer.hasRemaining()) {
                    String strA006 = A00(byteBuffer);
                    this.A05 = strA006 == null ? null : C9ZA.valueOf(strA006);
                } else {
                    this.A05 = null;
                }
                if (byteBuffer.hasRemaining()) {
                    this.A06 = Boolean.valueOf(Boolean.parseBoolean(A00(byteBuffer)));
                } else {
                    this.A06 = false;
                }
                if (byteBuffer.hasRemaining()) {
                    this.A0D = A00(byteBuffer);
                } else {
                    this.A0D = null;
                }
            } catch (IllegalArgumentException | IllegalStateException | BufferUnderflowException e3) {
                e = e3;
                str = strA003;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(e.getMessage());
                sbA0k2.append(" -- ByteBuffer size:");
                sbA0k2.append(iRemaining);
                sbA0k2.append(", effect id:");
                sbA0k2.append(str);
                throw AnonymousClass001.A0H(C18P.A0n(", error string:", strA00, sbA0k2));
            }
        } catch (IllegalArgumentException | IllegalStateException | BufferUnderflowException e4) {
            e = e4;
        }
    }

    public static String A00(ByteBuffer byteBuffer) {
        int i = byteBuffer.getInt();
        if (i == -1) {
            return null;
        }
        if (i < 0) {
            throw AnonymousClass001.A0P("read the wrong cache");
        }
        if (i == 0) {
            throw AnonymousClass001.A0P("the number of bytes shouldn't be 0");
        }
        if (i > 4096) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("trying to allocate ", " bytes which exceeds the buffer limit.", i));
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new String(bArr);
    }

    public static void A01(ByteBuffer byteBuffer, String str) {
        if (str == null) {
            byteBuffer.putInt(-1);
        } else {
            byteBuffer.putInt(str.getBytes().length);
            byteBuffer.put(str.getBytes());
        }
    }

    public String A02() {
        ARAssetType aRAssetType = this.A02;
        int iOrdinal = aRAssetType.ordinal();
        if (iOrdinal == 0) {
            EffectAssetType effectAssetType = this.A04;
            if (effectAssetType == null) {
                return null;
            }
            return effectAssetType.name();
        }
        if (iOrdinal == 1) {
            VersionedCapability versionedCapability = this.A00;
            AnonymousClass066.A00(versionedCapability);
            return versionedCapability.toServerValue();
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            throw C18O.A0W("Unsupported asset type: ", aRAssetType.toString());
        }
        MHO mho = this.A0E;
        AnonymousClass066.A00(mho);
        return mho.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LBB(ARAssetType aRAssetType, ARRequestAsset.CompressionMethod compressionMethod, EffectAssetType effectAssetType, MHO mho, C9ZA c9za, VersionedCapability versionedCapability, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        switch (aRAssetType.ordinal()) {
            case 0:
                if (str2 == null) {
                    AnonymousClass066.A00(str2);
                    throw C0RU.createAndThrow();
                }
                this.A09 = str;
                this.A0A = str2;
                this.A0B = str3;
                this.A02 = aRAssetType;
                this.A00 = versionedCapability;
                if (aRAssetType != ARAssetType.EFFECT) {
                    effectAssetType = null;
                } else if (effectAssetType == null) {
                    effectAssetType = EffectAssetType.NORMAL_EFFECT;
                }
                this.A04 = effectAssetType;
                this.A0C = str4;
                this.A03 = compressionMethod;
                this.A01 = i;
                this.A08 = str5;
                this.A07 = bool;
                this.A05 = c9za;
                this.A0E = mho;
                this.A06 = bool2;
                this.A0D = str6;
                return;
            case 1:
                AnonymousClass066.A04(AnonymousClass001.A1T(str2));
                AnonymousClass066.A00(versionedCapability);
                AnonymousClass066.A04(str4 == null);
                this.A09 = str;
                this.A0A = str2;
                this.A0B = str3;
                this.A02 = aRAssetType;
                this.A00 = versionedCapability;
                if (aRAssetType != ARAssetType.EFFECT) {
                }
                this.A04 = effectAssetType;
                this.A0C = str4;
                this.A03 = compressionMethod;
                this.A01 = i;
                this.A08 = str5;
                this.A07 = bool;
                this.A05 = c9za;
                this.A0E = mho;
                this.A06 = bool2;
                this.A0D = str6;
                return;
            case 2:
            case 3:
                AnonymousClass066.A00(mho);
                AnonymousClass066.A00(str5);
                this.A09 = str;
                this.A0A = str2;
                this.A0B = str3;
                this.A02 = aRAssetType;
                this.A00 = versionedCapability;
                if (aRAssetType != ARAssetType.EFFECT) {
                }
                this.A04 = effectAssetType;
                this.A0C = str4;
                this.A03 = compressionMethod;
                this.A01 = i;
                this.A08 = str5;
                this.A07 = bool;
                this.A05 = c9za;
                this.A0E = mho;
                this.A06 = bool2;
                this.A0D = str6;
                return;
            case 4:
                this.A09 = str;
                this.A0A = str2;
                this.A0B = str3;
                this.A02 = aRAssetType;
                this.A00 = versionedCapability;
                if (aRAssetType != ARAssetType.EFFECT) {
                }
                this.A04 = effectAssetType;
                this.A0C = str4;
                this.A03 = compressionMethod;
                this.A01 = i;
                this.A08 = str5;
                this.A07 = bool;
                this.A05 = c9za;
                this.A0E = mho;
                this.A06 = bool2;
                this.A0D = str6;
                return;
            case 5:
                AnonymousClass066.A00(str5);
                this.A09 = str;
                this.A0A = str2;
                this.A0B = str3;
                this.A02 = aRAssetType;
                this.A00 = versionedCapability;
                if (aRAssetType != ARAssetType.EFFECT) {
                }
                this.A04 = effectAssetType;
                this.A0C = str4;
                this.A03 = compressionMethod;
                this.A01 = i;
                this.A08 = str5;
                this.A07 = bool;
                this.A05 = c9za;
                this.A0E = mho;
                this.A06 = bool2;
                this.A0D = str6;
                return;
            default:
                throw AnonymousClass002.A05(aRAssetType, "Got unsupported type: ", AnonymousClass001.A0k());
        }
    }
}
