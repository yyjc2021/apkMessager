package com.facebook.messaging.msys.facebookmessaging.extensions.datatranslator;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18190lo;
import p000X.AbstractC57752iI;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C0C9;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C130766Df;
import p000X.C18960nH;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C2d6;
import p000X.C2d9;
import p000X.C54982cl;
import p000X.C5QF;
import p000X.C5VO;
import p000X.C5VS;
import p000X.C5VT;
import p000X.C8VT;
import p000X.C95A;
import p000X.EnumC55002cn;
import p000X.EnumC55022cq;
import p000X.GBV;

/* loaded from: classes5.dex */
public final class MsysFacebookMessagingTempMessageAttachmentListUtil {
    public final Map A00 = Collections.synchronizedMap(new HashMap());
    public final C0M4 A01 = new C271818c(284);

    /* JADX WARN: Removed duplicated region for block: B:158:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C54982cl A00(Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, Integer num3, Integer num4, Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, int i) {
        EnumC55002cn enumC55002cn;
        boolean z;
        ImageData imageDataA01;
        WaveformData waveformData;
        ImmutableList immutableListBuild;
        String str22 = str3;
        String str23 = str19;
        String str24 = str4;
        Uri uriA04 = null;
        C54982cl c54982cl = new C54982cl(str, str2);
        c54982cl.A0G = str;
        switch (i) {
            case 1:
                enumC55002cn = EnumC55002cn.STICKER;
                break;
            case 2:
                enumC55002cn = EnumC55002cn.IMAGE;
                break;
            case 3:
                enumC55002cn = EnumC55002cn.ANIMATED_IMAGE;
                break;
            case 4:
                enumC55002cn = EnumC55002cn.VIDEO;
                break;
            case 5:
                enumC55002cn = EnumC55002cn.AUDIO;
                break;
            case 6:
                enumC55002cn = EnumC55002cn.FILE;
                break;
            case 7:
                enumC55002cn = EnumC55002cn.XMA;
                break;
            case 8:
                enumC55002cn = EnumC55002cn.EPHEMERAL_IMAGE;
                break;
            case 9:
                enumC55002cn = EnumC55002cn.EPHEMERAL_VIDEO;
                break;
            case 10:
                enumC55002cn = EnumC55002cn.SELFIE_STICKER;
                break;
            case 11:
            case 12:
            case 13:
            default:
                C18960nH.A0O("com.facebook.messaging.msys.facebookmessaging.extensions.datatranslator.MsysFacebookMessagingTempMessageAttachmentListUtil", "Not supported attachment type: %d", Integer.valueOf(i));
                enumC55002cn = EnumC55002cn.NONE;
                break;
            case 14:
                enumC55002cn = EnumC55002cn.POWER_UP;
                break;
            case 15:
                enumC55002cn = EnumC55002cn.THIRD_PARTY_STICKER;
                break;
            case 16:
                enumC55002cn = EnumC55002cn.BROADCAST_CHANNEL_PROMPT_SUBMISSION;
                break;
        }
        c54982cl.A04 = enumC55002cn;
        if (str3 == null) {
            str22 = "not available";
        }
        c54982cl.A0H = str22;
        c54982cl.A00 = (int) (l != null ? l.longValue() : -1L);
        c54982cl.A0F = str16;
        c54982cl.A0L = str17;
        c54982cl.A0A = null;
        c54982cl.A03 = l5 != null ? l5.longValue() : -1L;
        c54982cl.A0M = str18;
        Boolean bool4 = Boolean.TRUE;
        c54982cl.A0Q = bool4.equals(bool);
        if (str19 == null) {
            str23 = "";
        }
        c54982cl.A0E = str23;
        c54982cl.A0I = str20;
        if (num4 != null) {
            c54982cl.A09 = num4;
        }
        if (bool2 != null) {
            z = bool2.booleanValue();
        }
        c54982cl.A0P = Boolean.valueOf(z).booleanValue();
        c54982cl.A0B = str21;
        c54982cl.A0O = bool4.equals(bool3);
        if ((i != 2 && i != 8 && i != 15) || str5 == null) {
            if (i == 3 || i == 14) {
                if (str8 != null) {
                    c54982cl.A0K = A04(str7, i);
                    imageDataA01 = A01(num, num2, str8, str8, str9, str7, true);
                }
            } else if (i == 5) {
                if (str5 != null) {
                    if (str4 == null) {
                        str24 = "audio/*";
                    }
                    c54982cl.A0K = str24;
                    long jLongValue = l2 != null ? l2.longValue() : 0L;
                    if (str10 == null || num3 == null) {
                        waveformData = null;
                    } else {
                        ImmutableList.m410of();
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        if (!mobileConfigUnsafeContext.Ac4(36321645069485818L) || str10.length() < mobileConfigUnsafeContext.AxI(36603120046250630L)) {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            StringBuilder sb = new StringBuilder();
                            int length = str10.length();
                            if (length >= 0) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 != length && str10.charAt(i2) != ',') {
                                        sb.append(str10.charAt(i2));
                                    } else if (sb.length() > 0) {
                                        String string = sb.toString();
                                        C24750yX.A0C(string);
                                        Double dA0j = AbstractC18190lo.A0j(string);
                                        if (dA0j != null) {
                                            builder.add((Object) dA0j);
                                        }
                                        sb.setLength(0);
                                    }
                                    if (i2 != length) {
                                        i2++;
                                    }
                                }
                            }
                            immutableListBuild = builder.build();
                        } else {
                            immutableListBuild = ImmutableList.m410of();
                        }
                        C24750yX.A0C(immutableListBuild);
                        waveformData = new WaveformData(immutableListBuild, num3.intValue());
                    }
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(str5);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    c54982cl.A05 = new AudioData(uriA042, waveformData, l3, str2, str11, str12, str13, str14, str15, (int) (jLongValue / 1000), (int) jLongValue, false);
                    return c54982cl;
                }
            } else if ((i == 4 || i == 9) && str5 != null) {
                c54982cl.A0K = A04(str24, i);
                String str25 = str5;
                if (str8 != null) {
                    str25 = str8;
                }
                int iIntValue = num != null ? num.intValue() : -1;
                int iIntValue2 = num2 != null ? num2.intValue() : -1;
                int iLongValue = (int) ((l2 != null ? l2.longValue() : 0L) / 1000);
                EnumC55022cq enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                Uri uriA043 = null;
                try {
                    uriA043 = C0C4.A04(str5);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                if (uriA043 == null) {
                    Preconditions.checkNotNull(uriA043);
                    throw C0RU.createAndThrow();
                }
                try {
                    uriA04 = C0C4.A04(str25);
                } catch (SecurityException | UnsupportedOperationException unused3) {
                }
                VideoData videoData = new VideoData(uriA043, uriA04, enumC55022cq, str9, iIntValue, iIntValue2, 0, iLongValue, 0);
                videoData.A0E = str6;
                c54982cl.A08 = videoData;
                return c54982cl;
            }
            c54982cl.A0K = A04(null, i);
            if (i == 1) {
                c54982cl.A01 = l4 != null ? l4.longValue() : 0L;
                return c54982cl;
            }
            return c54982cl;
        }
        c54982cl.A0K = A04(str24, i);
        imageDataA01 = A01(num, num2, str5, str8, str9, str24, false);
        c54982cl.A07 = imageDataA01;
        return c54982cl;
    }

    public static ImageData A01(Integer num, Integer num2, String str, String str2, String str3, String str4, boolean z) {
        String str5 = str3;
        HashMap map = new HashMap();
        C8VT c8vtA00 = C8VT.A00(str4);
        C2d6 c2d6 = C2d6.A02;
        int iIntValue = num != null ? num.intValue() : -1;
        int iIntValue2 = num2 != null ? num2.intValue() : -1;
        map.put(c2d6, new ImageUrl(iIntValue2, str, iIntValue));
        if (str2 != null) {
            map.put(C2d6.A03, new ImageUrl(iIntValue2, str2, iIntValue));
        }
        AttachmentImageMap attachmentImageMap = new AttachmentImageMap(c8vtA00, map);
        int iIntValue3 = num != null ? num.intValue() : -1;
        int iIntValue4 = num2 != null ? num2.intValue() : -1;
        AttachmentImageMap attachmentImageMap2 = attachmentImageMap;
        if (!z) {
            attachmentImageMap2 = null;
        }
        C2d9 c2d9 = C2d9.NONQUICKCAM;
        if (str3 == null) {
            str5 = "";
        }
        return new ImageData(attachmentImageMap, attachmentImageMap2, c2d9, str5, "", iIntValue3, iIntValue4, false);
    }

    private String A02(C130766Df c130766Df, int i) {
        String string = c130766Df.mResultSet.getString(i, 36);
        if (string != null) {
            return string;
        }
        return ((C0C9) this.A01.get()).A04(c130766Df.mResultSet.getNullableLong(i, 20), c130766Df.mResultSet.getString(i, 18), c130766Df.mResultSet.getString(i, 19), false);
    }

    private String A03(C130766Df c130766Df, int i) {
        return ((C0C9) this.A01.get()).A04(c130766Df.mResultSet.getNullableLong(i, 28), c130766Df.mResultSet.getString(i, 26), c130766Df.mResultSet.getString(i, 27), false);
    }

    public static String A04(String str, int i) {
        if (str != null) {
            return str;
        }
        if (i == 2 || i == 3) {
            return "image/*";
        }
        if (i != 4) {
            if (i == 5) {
                return "audio/*";
            }
            if (i == 8) {
                return "image/*";
            }
            if (i != 9) {
                return (i == 14 || i == 15) ? "image/*" : "*/*";
            }
        }
        return AnonymousClass000.A00(83);
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0392  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(FbUserSession fbUserSession, C5QF c5qf, C130766Df c130766Df) {
        CQLResultSet cQLResultSet;
        int i;
        int iAZp;
        C5VO c5vo;
        MediaResource mediaResource;
        String string;
        EphemeralMediaState ephemeralMediaState;
        if (c130766Df.mResultSet.getCount() != 0) {
            ArrayList arrayList = new ArrayList();
            int count = c130766Df.mResultSet.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                int iAZp2 = c130766Df.AZp(i2);
                String string2 = c130766Df.mResultSet.getString(i2, 9);
                String string3 = c130766Df.mResultSet.getString(i2, 1);
                String string4 = c130766Df.mResultSet.getString(i2, 11);
                Long nullableLong = c130766Df.mResultSet.getNullableLong(i2, 12);
                String string5 = c130766Df.mResultSet.getString(i2, 21);
                String strA02 = A02(c130766Df, i2);
                String string6 = c130766Df.mResultSet.getString(i2, 25);
                String string7 = c130766Df.mResultSet.getString(i2, 29);
                String strA03 = A03(c130766Df, i2);
                Integer nullableInteger = c130766Df.mResultSet.getNullableInteger(i2, 33);
                Integer nullableInteger2 = c130766Df.mResultSet.getNullableInteger(i2, 34);
                String string8 = c130766Df.mResultSet.getString(i2, 30);
                C54982cl c54982clA00 = A00(c130766Df.mResultSet.getNullableBoolean(i2, 165), Boolean.valueOf(c130766Df.mResultSet.getNullableBoolean(i2, 205) != null ? c130766Df.mResultSet.getNullableBoolean(i2, 205).booleanValue() : false), c130766Df.mResultSet.getNullableBoolean(i2, 221), nullableInteger, nullableInteger2, c130766Df.mResultSet.getNullableInteger(i2, 189), c130766Df.mResultSet.getNullableInteger(i2, 178), nullableLong, c130766Df.mResultSet.getNullableLong(i2, 22), c130766Df.mResultSet.getNullableLong(i2, 213), c130766Df.mResultSet.getNullableLong(i2, 145), c130766Df.mResultSet.getNullableLong(i2, 157), string2, string3, string4, string5, strA02, string6, string7, strA03, string8, c130766Df.mResultSet.getString(i2, 188), c130766Df.mResultSet.getString(i2, 208), c130766Df.mResultSet.getString(i2, 209), c130766Df.mResultSet.getString(i2, 210), c130766Df.mResultSet.getString(i2, 211), c130766Df.mResultSet.getString(i2, 212), c130766Df.mResultSet.getString(i2, 92), c130766Df.mResultSet.getString(i2, 93), c130766Df.mResultSet.getString(i2, 8), null, c130766Df.mResultSet.getString(i2, 179), c130766Df.mResultSet.getString(i2, 218), iAZp2);
                if (iAZp2 == 8 || iAZp2 == 9) {
                    Integer numValueOf = Integer.valueOf(iAZp2);
                    Integer nullableInteger3 = c130766Df.mResultSet.getNullableInteger(i2, 161);
                    Long nullableLong2 = c130766Df.mResultSet.getNullableLong(i2, 162);
                    if (nullableInteger3 == null) {
                        ephemeralMediaState = EphemeralMediaState.EXPIRED;
                        int iIntValue = numValueOf.intValue();
                        c54982clA00.A06 = new EphemeralMediaData(ephemeralMediaState, iIntValue == 8 ? iIntValue != 9 ? EphemeralMediaType.UNKNOWN : EphemeralMediaType.VIDEO : EphemeralMediaType.PHOTO, AbstractC93754aD.A09(nullableLong2));
                    } else {
                        int iIntValue2 = nullableInteger3.intValue();
                        if (iIntValue2 == 0) {
                            ephemeralMediaState = EphemeralMediaState.PERMANENT;
                        } else if (iIntValue2 == 1) {
                            ephemeralMediaState = EphemeralMediaState.UNSEEN;
                        } else if (iIntValue2 == 2) {
                            ephemeralMediaState = EphemeralMediaState.SEEN;
                        } else if (iIntValue2 == 3) {
                            ephemeralMediaState = EphemeralMediaState.REPLAYED;
                        }
                        int iIntValue3 = numValueOf.intValue();
                        c54982clA00.A06 = new EphemeralMediaData(ephemeralMediaState, iIntValue3 == 8 ? iIntValue3 != 9 ? EphemeralMediaType.UNKNOWN : EphemeralMediaType.VIDEO : EphemeralMediaType.PHOTO, AbstractC93754aD.A09(nullableLong2));
                    }
                }
                arrayList.add(new Attachment(c54982clA00));
            }
            c5qf.A0F(arrayList);
            boolean z = false;
            if (AbstractC57752iI.A00(c130766Df.mResultSet.getString(0, 9), c130766Df.mResultSet.getString(0, 8)) && (string = c130766Df.mResultSet.getString(0, 18)) != null && (string.startsWith("/") || string.startsWith("file://"))) {
                z = true;
            }
            int iAZp3 = c130766Df.AZp(0);
            if (iAZp3 == 2 || iAZp3 == 3 || iAZp3 == 4 || z) {
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < c130766Df.mResultSet.getCount(); i3++) {
                    if (z || (c130766Df.mResultSet.getNullableInteger(i3, 33) != null && c130766Df.mResultSet.getNullableInteger(i3, 34) != null && c130766Df.mResultSet.getString(i3, 8) != null)) {
                        String string9 = c130766Df.mResultSet.getString(i3, 8);
                        String strA032 = (c130766Df.AZp(i3) == 3 || c130766Df.AZp(i3) == 14) ? A03(c130766Df, i3) : A02(c130766Df, i3);
                        if (c130766Df.AZp(i3) == 3 || c130766Df.AZp(i3) == 14) {
                            cQLResultSet = c130766Df.mResultSet;
                            i = 29;
                        } else {
                            cQLResultSet = c130766Df.mResultSet;
                            i = 21;
                        }
                        String string10 = cQLResultSet.getString(i3, i);
                        if (string9 != null) {
                            Map map = this.A00;
                            if (map.containsKey(string9)) {
                                strA032 = AnonymousClass001.A0c(string9, map);
                            } else if (strA032 != null) {
                                if (strA032.startsWith("/")) {
                                    strA032 = AbstractC10760Rg.A0Z("file://", Uri.encode(strA032, "/"));
                                    this.A00.put(string9, strA032);
                                }
                                Comparator comparator = MediaResource.A1H;
                                C5VS c5vs = new C5VS();
                                c5vs.A06(C5VT.A0S);
                                c5vs.A0x = string10;
                                iAZp = c130766Df.AZp(i3);
                                if (iAZp != 2) {
                                    c5vo = C5VO.A0G;
                                } else if (iAZp == 3) {
                                    c5vo = C5VO.A03;
                                } else if (iAZp == 4) {
                                    c5vo = C5VO.A0I;
                                } else if (iAZp == 5) {
                                    c5vo = C5VO.A04;
                                } else if (iAZp == 6) {
                                    c5vo = C5VO.A0A;
                                } else if (iAZp != 14) {
                                    C18960nH.A0O("com.facebook.messaging.msys.facebookmessaging.extensions.datatranslator.MsysFacebookMessagingTempMessageAttachmentListUtil", "Not supported attachment type: %d", AnonymousClass001.A1Z(iAZp));
                                    c5vo = C5VO.A0F;
                                }
                                c5vs.A0R = c5vo;
                                Uri uriA04 = null;
                                try {
                                    uriA04 = C0C4.A04(strA032);
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                                Preconditions.checkNotNull(uriA04);
                                c5vs.A03(uriA04);
                                Integer nullableInteger4 = c130766Df.mResultSet.getNullableInteger(i3, 33);
                                c5vs.A04 = nullableInteger4 != null ? nullableInteger4.intValue() : 0;
                                Integer nullableInteger5 = c130766Df.mResultSet.getNullableInteger(i3, 34);
                                c5vs.A00 = nullableInteger5 != null ? nullableInteger5.intValue() : 0;
                                c5vs.A18 = false;
                                Long nullableLong3 = c130766Df.mResultSet.getNullableLong(i3, 22);
                                c5vs.A08 = nullableLong3 != null ? nullableLong3.longValue() : -1L;
                                if (c130766Df.mResultSet.getString(i3, 26) != null) {
                                    Uri uriA042 = null;
                                    try {
                                        uriA042 = C0C4.A04(c130766Df.mResultSet.getString(i3, 26));
                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                    }
                                    c5vs.A0F = uriA042;
                                }
                                if (c130766Df.mResultSet.getNullableLong(i3, 86) != null) {
                                    GBV gbv = new GBV();
                                    gbv.A04 = c130766Df.mResultSet.getNullableLong(i3, 86).toString();
                                    String string11 = c130766Df.mResultSet.getString(i3, 88);
                                    if (string11 != null) {
                                        gbv.A09 = string11;
                                    }
                                    String string12 = c130766Df.mResultSet.getString(i3, 87);
                                    if (string12 != null) {
                                        gbv.A06 = string12;
                                    }
                                    c5vs.A0J = new ContentAppAttribution(gbv);
                                    c5vs.A0s = AbstractC93734aB.A16(c130766Df, i3, 87);
                                }
                                if (c130766Df.AZp(i3) == 4) {
                                    c5vs.A0n = c130766Df.mResultSet.getString(i3, 25);
                                }
                                mediaResource = new MediaResource(c5vs);
                                if (mediaResource.A0R == C5VO.A0I) {
                                    C95A c95a = (C95A) C1C7.A04(fbUserSession, 66657);
                                    String string13 = c130766Df.mResultSet.getString(i3, 8);
                                    Preconditions.checkNotNull(string13);
                                    c95a.A01.put(string13, mediaResource);
                                }
                                arrayList2.add(mediaResource);
                            }
                            if (strA032 != null) {
                                Comparator comparator2 = MediaResource.A1H;
                                C5VS c5vs2 = new C5VS();
                                c5vs2.A06(C5VT.A0S);
                                c5vs2.A0x = string10;
                                iAZp = c130766Df.AZp(i3);
                                if (iAZp != 2) {
                                }
                                c5vs2.A0R = c5vo;
                                Uri uriA043 = null;
                                uriA043 = C0C4.A04(strA032);
                                Preconditions.checkNotNull(uriA043);
                                c5vs2.A03(uriA043);
                                Integer nullableInteger42 = c130766Df.mResultSet.getNullableInteger(i3, 33);
                                c5vs2.A04 = nullableInteger42 != null ? nullableInteger42.intValue() : 0;
                                Integer nullableInteger52 = c130766Df.mResultSet.getNullableInteger(i3, 34);
                                c5vs2.A00 = nullableInteger52 != null ? nullableInteger52.intValue() : 0;
                                c5vs2.A18 = false;
                                Long nullableLong32 = c130766Df.mResultSet.getNullableLong(i3, 22);
                                c5vs2.A08 = nullableLong32 != null ? nullableLong32.longValue() : -1L;
                                if (c130766Df.mResultSet.getString(i3, 26) != null) {
                                }
                                if (c130766Df.mResultSet.getNullableLong(i3, 86) != null) {
                                }
                                if (c130766Df.AZp(i3) == 4) {
                                }
                                mediaResource = new MediaResource(c5vs2);
                                if (mediaResource.A0R == C5VO.A0I) {
                                }
                                arrayList2.add(mediaResource);
                            }
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    c5qf.A0H(arrayList2);
                }
            }
            if (c130766Df.mResultSet.getCount() != 0) {
                int iAZp4 = c130766Df.AZp(0);
                Long nullableLong4 = c130766Df.mResultSet.getNullableLong(0, 86);
                if (iAZp4 != 3 || nullableLong4 == null) {
                    return;
                }
                GBV gbv2 = new GBV();
                gbv2.A04 = nullableLong4.toString();
                c5qf.A0A = new ContentAppAttribution(gbv2);
            }
        }
    }
}
