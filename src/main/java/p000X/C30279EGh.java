package p000X;

import com.facebook.graphservice.factory.GraphQLServiceFactory;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.MsysOpenMessagingAttachmentDeletionPluginPostmailbox;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EGh */
/* loaded from: classes7.dex */
public final class C30279EGh implements Supplier {

    /* renamed from: $t */
    public final int f1661$t;
    public final Object A00;

    @NeverInline
    public C30279EGh(Object obj, int i) {
        this.f1661$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.Supplier
    public /* bridge */ /* synthetic */ Object get() {
        Object obj;
        ImageAttachmentData imageAttachmentData;
        ImageAttachmentUris imageAttachmentUris;
        VideoAttachmentData videoAttachmentDataA00;
        EIM eimAyG;
        switch (this.f1661$t) {
            case 0:
                return ((C4Cr) this.A00).A00();
            case 1:
                EIG eig = (EIG) this.A00;
                obj = null;
                if (EIG.A01(eig)) {
                    try {
                        String strA06 = eig.A06();
                        String strA05 = eig.A05();
                        if (strA05 == null) {
                            C2N6.A07(strA05, "mediaId");
                            throw C0RU.createAndThrow();
                        }
                        String strA07 = eig.A07();
                        String string = null;
                        if (EIG.A02(eig)) {
                            MontageCard montageCard = eig.A01;
                            if (montageCard.A07.equals(EnumC54922cc.A06) && (videoAttachmentDataA00 = ((C64M) eig.A05.get()).A00(eig.A00, montageCard)) != null && videoAttachmentDataA00.A00() != null && videoAttachmentDataA00.A00().A07 != null) {
                                string = videoAttachmentDataA00.A00().A07.toString();
                            }
                        }
                        String string2 = null;
                        if (EIG.A01(eig)) {
                            MontageCard montageCard2 = eig.A01;
                            EnumC54922cc enumC54922cc = montageCard2.A07;
                            if (enumC54922cc == EnumC54922cc.A06) {
                                string2 = eig.A06();
                            } else if (enumC54922cc == EnumC54922cc.A03 || enumC54922cc == EnumC54922cc.A04) {
                                ImmutableList immutableListA01 = ((C64M) eig.A05.get()).A01(eig.A00, montageCard2);
                                if (!immutableListA01.isEmpty()) {
                                    string2 = EJP.A01((ImageAttachmentData) immutableListA01.get(0))[0].A05.toString();
                                }
                            }
                        }
                        int i = !EIG.A02(eig) ? 0 : (int) eig.A01.A04;
                        int iA04 = eig.A04();
                        int iA03 = eig.A03();
                        String string3 = null;
                        if (EIG.A02(eig)) {
                            C0M4 c0m4 = eig.A05;
                            C64M c64m = (C64M) c0m4.get();
                            MontageCard montageCard3 = eig.A01;
                            if (c64m.A02(montageCard3)) {
                                ImmutableList immutableListA012 = ((C64M) c0m4.get()).A01(eig.A00, montageCard3);
                                if (!immutableListA012.isEmpty() && (imageAttachmentData = (ImageAttachmentData) immutableListA012.get(0)) != null && (imageAttachmentUris = imageAttachmentData.A05) != null) {
                                    string3 = imageAttachmentUris.A02.toString();
                                }
                            }
                        }
                        return new EIM(string3, string2, strA05, string, strA06, strA07, i, iA03, iA04);
                    } catch (IllegalArgumentException e) {
                        C18960nH.A0J(InterfaceC36408HRi.A00, "Illegal argument on MontageStoryCard media", e);
                        return null;
                    }
                }
                return obj;
            default:
                EIG eig2 = (EIG) this.A00;
                obj = null;
                if (EIG.A01(eig2) && (eimAyG = eig2.AyG()) != null) {
                    Object obj2 = HTY.A01;
                    TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), EJM.class, "Media", 1616276231);
                    TreeBuilderJNI treeBuilderJNIA0T2 = ECF.A0T(C58482jf.A00(), C64Z.class, "Image", -10228656);
                    treeBuilderJNIA0T2.setString(TraceFieldType.Uri, eimAyG.A07);
                    treeBuilderJNIA0T.setTree("low_res", treeBuilderJNIA0T2.getResult(C58462jc.class, -10228656));
                    ECF.A1O(treeBuilderJNIA0T, eig2.A05());
                    String str = eimAyG.A08;
                    treeBuilderJNIA0T.setString(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.PLAYABLE_URL, str);
                    treeBuilderJNIA0T.setString("playlist", (String) null);
                    treeBuilderJNIA0T.setInt("atom_size", (Integer) 0);
                    treeBuilderJNIA0T.setInt(TraceFieldType.Bitrate, (Integer) 0);
                    treeBuilderJNIA0T.setInt("hdBitrate", (Integer) 0);
                    treeBuilderJNIA0T.setString("preferredPlayableUrlString", eimAyG.A06);
                    treeBuilderJNIA0T.setInt("playable_duration_in_ms", Integer.valueOf(eimAyG.A00));
                    treeBuilderJNIA0T.setBoolean("is_viewability_logging_eligible", (Boolean) false);
                    GraphQLServiceFactory graphQLServiceFactoryA00 = C58482jf.A00();
                    if (str != null) {
                        TreeBuilderJNI treeBuilderJNIA0T3 = ECF.A0T(graphQLServiceFactoryA00, C64Z.class, "Image", -41828274);
                        treeBuilderJNIA0T3.setString(TraceFieldType.Uri, eimAyG.A04);
                        treeBuilderJNIA0T.setTree("stories_photo_uri", treeBuilderJNIA0T3.getResult(C58462jc.class, -41828274));
                        C64Z c64zA02 = C58462jc.A02();
                        c64zA02.A07(Property.ICON_TEXT_FIT_WIDTH, eimAyG.A02);
                        c64zA02.A07(Property.ICON_TEXT_FIT_HEIGHT, eimAyG.A01);
                        treeBuilderJNIA0T.setTree("stories_photo_size", c64zA02.getResult(C58462jc.class, -182933280));
                        treeBuilderJNIA0T.setInt("story_video_width", Integer.valueOf(eig2.A04()));
                        treeBuilderJNIA0T.setInt("story_video_height", Integer.valueOf(eig2.A03()));
                    } else {
                        C64Z c64zA0R = ECF.A0R(graphQLServiceFactoryA00, "Image", 796137874);
                        c64zA0R.setString(TraceFieldType.Uri, eimAyG.A04);
                        int i2 = eimAyG.A02;
                        c64zA0R.A07(Property.ICON_TEXT_FIT_WIDTH, i2);
                        int i3 = eimAyG.A01;
                        c64zA0R.A07(Property.ICON_TEXT_FIT_HEIGHT, i3);
                        treeBuilderJNIA0T.setTree("stories_video_thumbnail", c64zA0R.getResult(C58462jc.class, 796137874));
                        treeBuilderJNIA0T.setInt("story_video_width", Integer.valueOf(i2));
                        treeBuilderJNIA0T.setInt("story_video_height", Integer.valueOf(i3));
                        C64Z c64zA022 = C58462jc.A02();
                        c64zA022.A07(Property.ICON_TEXT_FIT_HEIGHT, eig2.A03());
                        c64zA022.A07(Property.ICON_TEXT_FIT_WIDTH, eig2.A04());
                        treeBuilderJNIA0T.setTree("stories_photo_size", c64zA022.getResult(C58462jc.class, -182933280));
                    }
                    EJO ejoA00 = EJN.A00();
                    TreeBuilderJNI treeBuilderJNIA0T4 = ECF.A0T(C58482jf.A00(), C64Z.class, "StoryAttachment", 906223158);
                    treeBuilderJNIA0T4.setTree("media", treeBuilderJNIA0T.getResult(C58462jc.class, 1616276231));
                    ejoA00.setTreeList("attachments", (Iterable) ImmutableList.m411of((Object) treeBuilderJNIA0T4.getResult(C58462jc.class, 906223158)));
                    return ejoA00.getResult(EJN.class, 332405866);
                }
                return obj;
        }
    }
}
