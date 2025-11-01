package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes6.dex */
public final class CWX {
    public FbUserSession A00;
    public CEv A01;

    /* JADX WARN: Removed duplicated region for block: B:142:0x0106 A[Catch: all -> 0x01f9, TryCatch #4 {all -> 0x01f9, blocks: (B:115:0x0022, B:117:0x0028, B:119:0x003b, B:121:0x0041, B:124:0x005b, B:126:0x0063, B:130:0x00e5, B:131:0x00e9, B:137:0x00fb, B:140:0x0100, B:147:0x0114, B:150:0x0119, B:157:0x012d, B:160:0x0132, B:163:0x013a, B:167:0x0172, B:169:0x018b, B:170:0x018f, B:172:0x0195, B:178:0x01a7, B:181:0x01ac, B:184:0x01b4, B:183:0x01b2, B:177:0x01a3, B:185:0x01cc, B:166:0x0164, B:162:0x0138, B:156:0x0129, B:152:0x011f, B:146:0x0110, B:142:0x0106, B:136:0x00f7, B:188:0x01e2, B:189:0x01e6, B:175:0x019d, B:134:0x00f1, B:154:0x0123, B:144:0x010a), top: B:208:0x0022, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x011f A[Catch: all -> 0x01f9, TryCatch #4 {all -> 0x01f9, blocks: (B:115:0x0022, B:117:0x0028, B:119:0x003b, B:121:0x0041, B:124:0x005b, B:126:0x0063, B:130:0x00e5, B:131:0x00e9, B:137:0x00fb, B:140:0x0100, B:147:0x0114, B:150:0x0119, B:157:0x012d, B:160:0x0132, B:163:0x013a, B:167:0x0172, B:169:0x018b, B:170:0x018f, B:172:0x0195, B:178:0x01a7, B:181:0x01ac, B:184:0x01b4, B:183:0x01b2, B:177:0x01a3, B:185:0x01cc, B:166:0x0164, B:162:0x0138, B:156:0x0129, B:152:0x011f, B:146:0x0110, B:142:0x0106, B:136:0x00f7, B:188:0x01e2, B:189:0x01e6, B:175:0x019d, B:134:0x00f1, B:154:0x0123, B:144:0x010a), top: B:208:0x0022, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0138 A[Catch: all -> 0x01f9, TryCatch #4 {all -> 0x01f9, blocks: (B:115:0x0022, B:117:0x0028, B:119:0x003b, B:121:0x0041, B:124:0x005b, B:126:0x0063, B:130:0x00e5, B:131:0x00e9, B:137:0x00fb, B:140:0x0100, B:147:0x0114, B:150:0x0119, B:157:0x012d, B:160:0x0132, B:163:0x013a, B:167:0x0172, B:169:0x018b, B:170:0x018f, B:172:0x0195, B:178:0x01a7, B:181:0x01ac, B:184:0x01b4, B:183:0x01b2, B:177:0x01a3, B:185:0x01cc, B:166:0x0164, B:162:0x0138, B:156:0x0129, B:152:0x011f, B:146:0x0110, B:142:0x0106, B:136:0x00f7, B:188:0x01e2, B:189:0x01e6, B:175:0x019d, B:134:0x00f1, B:154:0x0123, B:144:0x010a), top: B:208:0x0022, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01b2 A[Catch: all -> 0x01f9, TryCatch #4 {all -> 0x01f9, blocks: (B:115:0x0022, B:117:0x0028, B:119:0x003b, B:121:0x0041, B:124:0x005b, B:126:0x0063, B:130:0x00e5, B:131:0x00e9, B:137:0x00fb, B:140:0x0100, B:147:0x0114, B:150:0x0119, B:157:0x012d, B:160:0x0132, B:163:0x013a, B:167:0x0172, B:169:0x018b, B:170:0x018f, B:172:0x0195, B:178:0x01a7, B:181:0x01ac, B:184:0x01b4, B:183:0x01b2, B:177:0x01a3, B:185:0x01cc, B:166:0x0164, B:162:0x0138, B:156:0x0129, B:152:0x011f, B:146:0x0110, B:142:0x0106, B:136:0x00f7, B:188:0x01e2, B:189:0x01e6, B:175:0x019d, B:134:0x00f1, B:154:0x0123, B:144:0x010a), top: B:208:0x0022, inners: #0, #2, #3, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A00() {
        Object objA0u;
        Object objA0u2;
        Object objA0u3;
        ContentAppAttribution contentAppAttribution;
        Object objA0u4;
        SQLiteDatabase sQLiteDatabase = this.A01.get();
        AbstractC058503g.A01(sQLiteDatabase, 152047915);
        Cursor cursorQuery = sQLiteDatabase.query("recent_gif", null, null, null, null, null, null);
        C24750yX.A0C(cursorQuery);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        try {
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("list"));
                AbstractC165627oS.A0N().A00();
                if (string == null || string.length() == 0) {
                    immutableListM410of = null;
                } else {
                    AbstractC38141kx abstractC38141kxA0F = ((C47P) C272118f.A01(98421)).A0F(string);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int iA08 = abstractC38141kxA0F.A08();
                    for (int i = 0; i < iA08; i++) {
                        AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0F.A0E(i);
                        if (abstractC38141kxA0E != null) {
                            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0E, "resultId", null);
                            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0E, "appId", null);
                            String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0E, "mediaUrl", null);
                            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0E, "previewUrl", null);
                            int iA02 = C0FA.A02(abstractC38141kxA0E.A0G(Property.ICON_TEXT_FIT_WIDTH), 0);
                            int iA022 = C0FA.A02(abstractC38141kxA0E.A0G(Property.ICON_TEXT_FIT_HEIGHT), 0);
                            String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0E, "mimeType", null);
                            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0E, "appName", null);
                            long jA03 = C0FA.A03(abstractC38141kxA0E.A0G(TraceFieldType.Duration), 0L);
                            String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0E, "accessibilityLabel", null);
                            String strA0q8 = AbstractC93744aC.A0q(abstractC38141kxA0E, "contentAppAttributionAppId", null);
                            String strA0q9 = AbstractC93744aC.A0q(abstractC38141kxA0E, "contentAppAttributionAppName", null);
                            String strA0q10 = AbstractC93744aC.A0q(abstractC38141kxA0E, "mediaResourceType", null);
                            String strA0q11 = AbstractC93744aC.A0q(abstractC38141kxA0E, "sendSourceInterface", null);
                            String strA0q12 = AbstractC93744aC.A0q(abstractC38141kxA0E, "sendSourceType", null);
                            String strA0q13 = AbstractC93744aC.A0q(abstractC38141kxA0E, "sourceUri", null);
                            String strA0q14 = AbstractC93744aC.A0q(abstractC38141kxA0E, "sourceMimeType", null);
                            String strA0q15 = AbstractC93744aC.A0q(abstractC38141kxA0E, "sourceType", null);
                            if (strA0q2 != null && strA0q != null && strA0q3 != null) {
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                try {
                                    Uri uriA04 = C0C4.A04(strA0q3);
                                    if (uriA04 != null) {
                                        if (strA0q10 != null) {
                                            try {
                                                objA0u = C5VO.valueOf(strA0q10);
                                            } catch (Throwable th) {
                                                objA0u = AbstractC22352AkD.A0u(th);
                                            }
                                            if (objA0u instanceof C0AK) {
                                                objA0u = null;
                                            }
                                            C5VO c5vo = (C5VO) ((Enum) objA0u);
                                            if (c5vo == null) {
                                                c5vo = C5VO.A03;
                                            }
                                            if (strA0q11 != null) {
                                                try {
                                                    objA0u2 = C5VY.valueOf(strA0q11);
                                                } catch (Throwable th2) {
                                                    objA0u2 = AbstractC22352AkD.A0u(th2);
                                                }
                                                if (objA0u2 instanceof C0AK) {
                                                    objA0u2 = null;
                                                }
                                                C5VY c5vy = (C5VY) ((Enum) objA0u2);
                                                if (c5vy == null) {
                                                    c5vy = C5VY.A0q;
                                                }
                                                if (strA0q12 != null) {
                                                    try {
                                                        objA0u3 = C5VZ.valueOf(strA0q12);
                                                    } catch (Throwable th3) {
                                                        objA0u3 = AbstractC22352AkD.A0u(th3);
                                                    }
                                                    C5VZ c5vz = (C5VZ) ((Enum) (objA0u3 instanceof C0AK ? null : objA0u3));
                                                    if (c5vz == null) {
                                                        c5vz = C5VZ.A08;
                                                    }
                                                    MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(c5vy, c5vz);
                                                    C5VS c5vsA00 = C5VS.A00();
                                                    c5vsA00.A0G = uriA04;
                                                    c5vsA00.A0D = uriA04;
                                                    c5vsA00.A0F = uriA04;
                                                    c5vsA00.A1A = true;
                                                    c5vsA00.A00 = iA022;
                                                    c5vsA00.A04 = iA02;
                                                    c5vsA00.A0R = c5vo;
                                                    c5vsA00.A0x = strA0q5;
                                                    c5vsA00.A08 = jA03;
                                                    c5vsA00.A0Z = mediaResourceSendSource;
                                                    c5vsA00.A0h = strA0q7;
                                                    if (strA0q8 == null) {
                                                        contentAppAttribution = null;
                                                    } else {
                                                        GBV gbv = new GBV();
                                                        gbv.A04 = strA0q8;
                                                        gbv.A06 = strA0q9;
                                                        contentAppAttribution = new ContentAppAttribution(gbv);
                                                    }
                                                    c5vsA00.A0J = contentAppAttribution;
                                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                                    Uri uriA042 = null;
                                                    ImmutableList.m410of();
                                                    ImmutableList immutableListBuild = builder2.build();
                                                    C2N6.A07(immutableListBuild, "mediaItems");
                                                    if (strA0q4 != null) {
                                                        try {
                                                            uriA042 = C0C4.A04(strA0q4);
                                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                                        }
                                                    }
                                                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                                                    if (strA0q13 != null) {
                                                        try {
                                                            Uri uriA043 = C0C4.A04(strA0q13);
                                                            if (uriA043 != null) {
                                                                if (strA0q15 != null) {
                                                                    try {
                                                                        objA0u4 = C5VO.valueOf(strA0q15);
                                                                    } catch (Throwable th4) {
                                                                        objA0u4 = AbstractC22352AkD.A0u(th4);
                                                                    }
                                                                    if (objA0u4 instanceof C0AK) {
                                                                        objA0u4 = null;
                                                                    }
                                                                    C5VO c5vo2 = (C5VO) ((Enum) objA0u4);
                                                                    if (c5vo2 == null) {
                                                                        c5vo2 = C5VO.A03;
                                                                    }
                                                                    C5VS c5vs = new C5VS();
                                                                    c5vs.A08(mediaResourceA0p);
                                                                    c5vs.A0G = uriA043;
                                                                    c5vs.A0D = uriA043;
                                                                    c5vs.A0F = uriA043;
                                                                    c5vs.A0R = c5vo2;
                                                                    c5vs.A0x = strA0q14;
                                                                    mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                                                                }
                                                            }
                                                        } catch (SecurityException | UnsupportedOperationException unused2) {
                                                        }
                                                    }
                                                    builder.add((Object) new MessengerExternalMediaResource(uriA042, mediaResourceA0p, immutableListBuild, strA0q2, strA0q6, strA0q));
                                                }
                                            }
                                        }
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                }
                            }
                        }
                    }
                    immutableListM410of = builder.build();
                }
                sQLiteDatabase.setTransactionSuccessful();
            }
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, 298029491);
            return immutableListM410of == null ? C18N.A0c() : immutableListM410of;
        } catch (Throwable th5) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, -1597431565);
            throw th5;
        }
    }
}
