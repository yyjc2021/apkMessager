package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes5.dex */
public final class A4c {
    public static final Uri A00(C123075qq c123075qq, Integer num, String str) {
        int iA08;
        if (str != null) {
            if (AbstractC18130li.A08(str, "content_token=", 0, false) == -1) {
                return C0C4.A01(new C83953vD(C18P.A0O(), AnonymousClass000.A00(187)), str);
            }
            C03R c03rA17 = null;
            int iA082 = AbstractC18130li.A08(str, "content_token=", 0, false);
            if (iA082 > 0 && (iA08 = AbstractC18130li.A08(str, "?", 0, false)) > 0) {
                try {
                    c03rA17 = C18N.A17(C18O.A0c(C24750yX.A05(str, 17, iA08)), AbstractC93734aB.A18(str, iA082 + 14));
                } catch (NumberFormatException unused) {
                }
            }
            if (c03rA17 != null) {
                return c123075qq.A01(num, (String) c03rA17.second, null, AnonymousClass001.A07(c03rA17.first));
            }
        }
        return null;
    }

    public static void A01(SK6 sk6, InterfaceC21907AcR interfaceC21907AcR, InterfaceC118405he interfaceC118405he, AbstractC187598s8 abstractC187598s8, int i) {
        WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata;
        AbstractC187648sH abstractC187648sHA02;
        Integer numA0f;
        abstractC187598s8.A01(interfaceC21907AcR, interfaceC118405he);
        abstractC187598s8.A01(C69M.A00, new C186248pg(sk6.mResultSet.getBoolean(i, 212), 3));
        C5WM c5wm = C5WM.A00;
        Object objA00 = sk6.A00(i);
        if (objA00 == null || (abstractC187648sHA02 = ((AbstractC187648sH) objA00).A02(AnonymousClass631.class, "wearables_attribution_metadata")) == null) {
            wearablesAttributionMessageMetadata = null;
        } else {
            C190838yg c190838yg = new C190838yg(abstractC187648sHA02.A00);
            String strA0A = c190838yg.A0A("device_type");
            int iIntValue = (strA0A == null || (numA0f = AbstractC18180ln.A0f(strA0A, 10)) == null) ? 0 : numA0f.intValue();
            boolean zA0C = c190838yg.A0C(AbstractC93724aA.A00(379));
            String strA0A2 = c190838yg.A0A(AbstractC93724aA.A00(144));
            if (strA0A2 == null) {
                strA0A2 = "";
            }
            wearablesAttributionMessageMetadata = new WearablesAttributionMessageMetadata(iIntValue, strA0A2, zA0C);
        }
        abstractC187598s8.A01(c5wm, wearablesAttributionMessageMetadata);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ef  */
    /* JADX WARN: Type inference failed for: r3v28, types: [X.5WZ] */
    /* JADX WARN: Type inference failed for: r3v82, types: [X.5We] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList A02(FbUserSession fbUserSession, ThreadKey threadKey, ThreadKey threadKey2, SK6 sk6, C123075qq c123075qq, Long l) {
        String strA16;
        C6BV c6bv;
        C6HI c6hiAYS;
        C7FP c7fpAYP;
        String strA162;
        Float fValueOf;
        AbstractC187648sH abstractC187648sHA02;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c123075qq);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (sk6 != null) {
            int iA04 = C18N.A04(sk6);
            for (int i = 0; i < iA04; i++) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                String strValueOf = String.valueOf(sk6.mResultSet.getLong(i, 208));
                if (strValueOf != null) {
                    String string = sk6.mResultSet.getString(i, 209);
                    if (string == null) {
                        string = "";
                    }
                    C5W0 c5w0 = new C5W0(null, null, null, null, null, null, null, strValueOf, string, null, "", null, hashSetA0x, 0L, 0L, 0L);
                    String string2 = sk6.mResultSet.getString(i, 22);
                    if (string2 != null) {
                        ThreadKey threadKey3 = threadKey;
                        if (C24750yX.A0W("video/", zA0Q ? 1 : 0, string2) != zA0Q) {
                            if (C24750yX.A0W("image/", zA0Q ? 1 : 0, string2) == zA0Q) {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                if (C18N.A04(sk6) != 0) {
                                    Uri uriA00 = A00(c123075qq, C0RG.A0C, sk6.mResultSet.getString(i, 19));
                                    if (uriA00 != null) {
                                        String string3 = sk6.mResultSet.getString(i, 22);
                                        C130776Dg c130776Dg = new C130776Dg();
                                        c130776Dg.A00(sk6.mResultSet.getString(i, 10));
                                        if (string3 == null) {
                                            string3 = "not available";
                                        }
                                        c130776Dg.A0F = string3;
                                        c130776Dg.A02 = C18P.A03(sk6.mResultSet.getNullableInteger(i, 30));
                                        c130776Dg.A01 = C18P.A03(sk6.mResultSet.getNullableInteger(i, 31));
                                        c130776Dg.A01(uriA00.toString());
                                        c130776Dg.A04 = C18P.A03(sk6.mResultSet.getNullableInteger(i, 30));
                                        c130776Dg.A03 = C18P.A03(sk6.mResultSet.getNullableInteger(i, 31));
                                        c130776Dg.A0L = C18O.A1Y(sk6.mResultSet.getNullableBoolean(i, 188), zA0Q);
                                        c130776Dg.A0K = AnonymousClass001.A1P(sk6.mResultSet.getInteger(i, 11), EnumC55002cn.ANIMATED_IMAGE.value);
                                        String strValueOf2 = String.valueOf(A00(c123075qq, C0RG.A01, sk6.mResultSet.getString(i, 25)));
                                        c130776Dg.A0H = strValueOf2;
                                        if (strValueOf2 != null) {
                                            c130776Dg.A0I = sk6.mResultSet.getInteger(i, 8) > 0;
                                            c130776Dg.A00 = sk6.mResultSet.getInteger(i, 207);
                                            C5VS c5vsA00 = C5VS.A00();
                                            c5vsA00.A0G = uriA00;
                                            c5vsA00.A07(C5VO.A06);
                                            c5vsA00.A06(C5VT.A05);
                                            long j = sk6.mResultSet.getLong(i, 6);
                                            if (threadKey2 != null && threadKey2.A0w() == j) {
                                                threadKey3 = threadKey2;
                                            } else if (threadKey == null || threadKey3.A01 != j) {
                                                threadKey3 = null;
                                            }
                                            c5vsA00.A0K = threadKey3;
                                            c130776Dg.A06 = AbstractC93734aB.A0p(c5vsA00);
                                            builder.add((Object) new Photo(c130776Dg));
                                        } else {
                                            C2N6.A07(strValueOf2, "thumbnailUri");
                                        }
                                    }
                                }
                                C118365ha c118365ha = new C118365ha();
                                String strA163 = AbstractC93734aB.A16(sk6, i, zA0Q ? 1 : 0);
                                C24750yX.A0C(strA163);
                                c118365ha.A08 = strA163;
                                c118365ha.A00 = C1C4.A01(builder);
                                c118365ha.A02 = sk6.mResultSet.getLong(i, 7);
                                c118365ha.A02(c5w0);
                                C1299469t c1299469t = C1299469t.A00;
                                InterfaceC113135Si interfaceC113135SiA00 = sk6.A00(i);
                                c118365ha.A01(c1299469t, (interfaceC113135SiA00 == null || (c7fpAYP = interfaceC113135SiA00.AYP()) == null) ? null : new BotResponseMetadata((EnumC142706lu) c7fpAYP.A09("bot_response_product_type", EnumC142706lu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), null, null, null, null, C0RG.A00, null, null, null, null, "botResponseId", null, null, null, null, c7fpAYP.A0A("original_prompt_text"), null, null, null, null, false));
                                C5WY c5wy = C5WY.A00;
                                InterfaceC113135Si interfaceC113135SiA002 = sk6.A00(i);
                                AIGeneratedMetadata aIGeneratedMetadata = null;
                                aIGeneratedMetadata = null;
                                if (interfaceC113135SiA002 != null && (c6hiAYS = interfaceC113135SiA002.AYS()) != null) {
                                    List listA07 = C24750yX.A07(Boolean.valueOf(c6hiAYS.A0C("is_ai_generated")));
                                    List listA072 = C24750yX.A07(String.valueOf(c6hiAYS.A00.optLong("gen_ai_integrity_ent_id")));
                                    Enum enumA09 = c6hiAYS.A09("ai_product", C6HJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                    String string4 = enumA09 != null ? enumA09.toString() : null;
                                    if (string4 == null) {
                                        string4 = "";
                                    }
                                    List listA073 = C24750yX.A07(string4);
                                    String strA0A = c6hiAYS.A0A("original_prompt_text");
                                    if (strA0A == null) {
                                        strA0A = "";
                                    }
                                    List listA074 = C24750yX.A07(strA0A);
                                    String strA0A2 = c6hiAYS.A0A("imagine_intent_feature");
                                    aIGeneratedMetadata = new AIGeneratedMetadata(listA07, listA072, listA073, listA074, C24750yX.A07(strA0A2 != null ? strA0A2 : ""));
                                }
                                A01(sk6, c5wy, aIGeneratedMetadata, c118365ha, i);
                                Long nullableLong = sk6.mResultSet.getNullableLong(i, 5);
                                if (nullableLong != null) {
                                    c118365ha.A01(C69D.A00, new C130726Da(nullableLong.longValue()));
                                }
                                c6bv = new C5WZ(c118365ha);
                            } else if (C18N.A04(sk6) != 0 && (strA16 = AbstractC93734aB.A16(sk6, i, 22)) != null && C24750yX.A0W("application/", zA0Q ? 1 : 0, strA16) == zA0Q) {
                                Uri uriA002 = A00(c123075qq, C0RG.A0C, sk6.mResultSet.getString(i, 19));
                                if (uriA002 != null) {
                                    String strA164 = AbstractC93734aB.A16(sk6, i, zA0Q ? 1 : 0);
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    String string5 = sk6.mResultSet.getString(i, 12);
                                    if (string5 == null) {
                                        string5 = "";
                                    }
                                    long jA0A = AbstractC93754aD.A0A(sk6.mResultSet.getNullableLong(i, 13));
                                    C2N6.A07(strA164, "id");
                                    int integer = sk6.mResultSet.getInteger(i, 207);
                                    String string6 = sk6.mResultSet.getString(i, 22);
                                    if (string6 == null) {
                                        string6 = "not available";
                                    }
                                    builder2.add((Object) new Doc(uriA002, string5, strA164, string6, integer, jA0A));
                                    C6Fg c6Fg = new C6Fg();
                                    c6Fg.A00 = C1C4.A01(builder2);
                                    C24750yX.A0F(strA164);
                                    c6Fg.A03(strA164);
                                    c6Fg.A02 = sk6.mResultSet.getLong(i, 7);
                                    c6bv = new C6BV(c6Fg);
                                }
                            }
                            arrayListA0t.add(c6bv);
                        } else if (C18N.A04(sk6) != 0 && (strA162 = AbstractC93734aB.A16(sk6, i, 22)) != null && C24750yX.A0W("video/", zA0Q ? 1 : 0, strA162) == zA0Q) {
                            String string7 = sk6.mResultSet.getString(i, 19);
                            Integer num = C0RG.A0C;
                            Uri uriA003 = A00(c123075qq, num, string7);
                            if (uriA003 != null) {
                                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                String string8 = sk6.mResultSet.getString(i, 10);
                                if (string8 != null) {
                                    String string9 = sk6.mResultSet.getString(i, 24);
                                    if (string9 == null || C157987b0.A01(string9) || !C18N.A1X(C1CO.A03(), 72340525008950671L)) {
                                        string9 = null;
                                    }
                                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) new VideoDataSource(new RectF(VideoDataSource.A0D), null, A00(c123075qq, num, sk6.mResultSet.getString(i, 19)), C4DM.A05, EnumC90224Ix.A03, string9));
                                    if (immutableListM411of != null) {
                                        HashSet hashSetA0e = AbstractC93764aE.A0e("videoSources", hashSetA0x2, hashSetA0x2);
                                        Uri uriA004 = A00(c123075qq, C0RG.A01, sk6.mResultSet.getString(i, 25));
                                        Integer nullableInteger = sk6.mResultSet.getNullableInteger(i, 30);
                                        int iIntValue = nullableInteger != null ? nullableInteger.intValue() : -1;
                                        Integer nullableInteger2 = sk6.mResultSet.getNullableInteger(i, 31);
                                        int iIntValue2 = nullableInteger2 != null ? nullableInteger2.intValue() : -1;
                                        long jA09 = AbstractC93754aD.A09(sk6.mResultSet.getNullableLong(i, 23));
                                        EnumC55022cq enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                        C5VS c5vsA002 = C5VS.A00();
                                        c5vsA002.A0G = uriA003;
                                        c5vsA002.A07(C5VO.A07);
                                        c5vsA002.A06(C5VT.A0T);
                                        long j2 = sk6.mResultSet.getLong(i, 6);
                                        if (threadKey2 != null && threadKey2.A0w() == j2) {
                                            threadKey3 = threadKey2;
                                        } else if (threadKey == null || threadKey3.A01 != j2) {
                                            threadKey3 = null;
                                        }
                                        c5vsA002.A0K = threadKey3;
                                        VideoAttachment videoAttachment = new VideoAttachment(uriA004, enumC55022cq, AbstractC93734aB.A0p(c5vsA002), immutableListM411of, string8, hashSetA0e, iIntValue2, iIntValue, jA09, 0L, sk6.mResultSet.getInteger(i, 11) == EnumC55002cn.ANIMATED_IMAGE.value, C18O.A1Y(sk6.mResultSet.getNullableBoolean(i, 188), zA0Q), C18O.A1T(sk6.mResultSet.getInteger(i, 8)));
                                        Object objA00 = sk6.A00(i);
                                        if (objA00 == null || (abstractC187648sHA02 = ((AbstractC187648sH) objA00).A02(C188578ui.class, "video")) == null) {
                                            fValueOf = null;
                                            C140766iF c140766iF = new C140766iF(l != null ? l.toString() : null, fValueOf);
                                            C130846Do c130846Do = new C130846Do();
                                            String strA165 = AbstractC93734aB.A16(sk6, i, zA0Q ? 1 : 0);
                                            C24750yX.A0C(strA165);
                                            c130846Do.A08 = strA165;
                                            c130846Do.A00 = videoAttachment;
                                            c130846Do.A02 = sk6.mResultSet.getLong(i, 7);
                                            A01(sk6, C1296968u.A00, c140766iF, c130846Do, i);
                                            String strA166 = AbstractC93734aB.A16(sk6, i, zA0Q ? 1 : 0);
                                            C24750yX.A0C(strA166);
                                            c130846Do.A08 = strA166;
                                            c130846Do.A02(c5w0);
                                            c6bv = new C113945We(c130846Do);
                                            arrayListA0t.add(c6bv);
                                        } else {
                                            float fOptDouble = (float) abstractC187648sHA02.A00.optDouble("unified_upload_mos");
                                            fValueOf = Float.valueOf(fOptDouble);
                                            if (Float.isNaN(fOptDouble)) {
                                            }
                                            C140766iF c140766iF2 = new C140766iF(l != null ? l.toString() : null, fValueOf);
                                            C130846Do c130846Do2 = new C130846Do();
                                            String strA1652 = AbstractC93734aB.A16(sk6, i, zA0Q ? 1 : 0);
                                            C24750yX.A0C(strA1652);
                                            c130846Do2.A08 = strA1652;
                                            c130846Do2.A00 = videoAttachment;
                                            c130846Do2.A02 = sk6.mResultSet.getLong(i, 7);
                                            A01(sk6, C1296968u.A00, c140766iF2, c130846Do2, i);
                                            String strA1662 = AbstractC93734aB.A16(sk6, i, zA0Q ? 1 : 0);
                                            C24750yX.A0C(strA1662);
                                            c130846Do2.A08 = strA1662;
                                            c130846Do2.A02(c5w0);
                                            c6bv = new C113945We(c130846Do2);
                                            arrayListA0t.add(c6bv);
                                        }
                                    } else {
                                        C2N6.A07(immutableListM411of, "videoSources");
                                    }
                                } else {
                                    C2N6.A07(string8, "id");
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    C2N6.A07(strValueOf, "authorId");
                }
                throw C0RU.createAndThrow();
            }
        }
        return arrayListA0t;
    }
}
