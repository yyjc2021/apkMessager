package p000X;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.MsysOpenMessagingAttachmentDeletionPluginPostmailbox;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.6v2 */
/* loaded from: classes4.dex */
public final class C147916v2 {
    public final LruCache A00 = new LruCache(16);

    public InterfaceC147926v3 A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        LruCache lruCache = this.A00;
        InterfaceC147926v3 interfaceC147926v3 = (InterfaceC147926v3) lruCache.get(threadKey);
        if (interfaceC147926v3 != null) {
            return interfaceC147926v3;
        }
        AbstractC272018e.A05(67613);
        C147946v5 c147946v5 = new InterfaceC147926v3(threadKey) { // from class: X.6v5
            public Boolean A00;
            public Long A01;
            public final C273418w A02 = C273518x.A00(68999);
            public final ThreadKey A03;

            public C147946v5(ThreadKey threadKey2) {
                this.A03 = threadKey2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:168:0x00d3  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x00e5  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:218:0x01a0  */
            /* JADX WARN: Removed duplicated region for block: B:220:0x01ae  */
            /* JADX WARN: Removed duplicated region for block: B:249:0x022c  */
            /* JADX WARN: Removed duplicated region for block: B:268:0x026e  */
            @Override // p000X.InterfaceC147926v3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Map AyY(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, C83B c83b, int i) {
                String str;
                boolean z;
                C6S3 c6s3;
                Long lA0g;
                int i2;
                Object obj;
                C24750yX.A0G(fbUserSession, 0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ThreadKey threadKey2 = this.A03;
                boolean zA19 = threadKey2.A19();
                linkedHashMap.put("encrypted_thread", Boolean.valueOf(zA19));
                linkedHashMap.put("thread_type", Integer.valueOf(ThreadKey.A00(threadKey2.A06)));
                linkedHashMap.put("msys_thread_pk", String.valueOf(threadKey2.A0x()));
                C0M4 c0m4 = this.A02.A00;
                Object obj2 = ((C126865yN) c0m4.get()).A09.get();
                if (obj2 != null) {
                    linkedHashMap.put("thread_view_source", obj2);
                    if ("CHAT_HEAD".equals(obj2) && (obj = ((C126865yN) c0m4.get()).A0A.get()) != null) {
                        linkedHashMap.put("ch_flow_type", obj);
                    }
                }
                linkedHashMap.put("is_tlc_user", false);
                Boolean bool = this.A00;
                if (bool != null) {
                    linkedHashMap.put("is_cutover_thread", bool);
                }
                Long l = this.A01;
                if (l != null) {
                    linkedHashMap.put("consistent_thread_fbid", l);
                }
                Long lValueOf = this.A01;
                if (lValueOf != null) {
                    if (!threadKey2.A15()) {
                        lValueOf = Long.valueOf(threadKey2.A0w());
                    }
                    if (lValueOf != null) {
                        linkedHashMap.put("thread_fbid", lValueOf);
                    }
                }
                if (interfaceC164647mX != null) {
                    boolean z2 = interfaceC164647mX instanceof C5WZ;
                    if (z2) {
                        Photo photo = (Photo) AbstractC12100Xa.A0V(((C5WZ) interfaceC164647mX).A01);
                        str = photo != null ? photo.A0K ? "ThreadAnimatedImage" : "ThreadImage" : "Unknown";
                        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                        z = abstractC187088rA.A0F;
                        linkedHashMap.put("is-self-sent", Boolean.valueOf(z));
                        linkedHashMap.put("media_load_source", str);
                        if (zA19) {
                            linkedHashMap.put("is_sent_by_device", Boolean.valueOf(abstractC187088rA.A0A != null));
                        }
                        if (z) {
                            if (z2) {
                                ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                                if (immutableList.size() == 1 && str.equals("ThreadImage")) {
                                    linkedHashMap.put("sender_media_size_pixels_width", Integer.valueOf(((Photo) immutableList.get(0)).A02));
                                    i2 = ((Photo) immutableList.get(0)).A01;
                                } else if ((interfaceC164647mX instanceof C113945We) && str.equals("ThreadVideo")) {
                                    VideoAttachment videoAttachment = ((C113945We) interfaceC164647mX).A00;
                                    linkedHashMap.put("sender_media_size_pixels_width", Integer.valueOf(videoAttachment.A06));
                                    i2 = videoAttachment.A03;
                                }
                                linkedHashMap.put("sender_media_size_pixels_height", Integer.valueOf(i2));
                            }
                        }
                        c6s3 = (C6S3) interfaceC164647mX.B09(C6AA.A00);
                        if (c6s3 != null) {
                            Integer num = c6s3.A03;
                            if (num != null) {
                                linkedHashMap.put("resolution_code", num);
                            }
                            Boolean bool2 = c6s3.A00;
                            if (bool2 != null) {
                                linkedHashMap.put("is_cutover_thread", bool2);
                            }
                            Long l2 = c6s3.A06;
                            if (l2 != null) {
                                linkedHashMap.put("att_pk", l2);
                            }
                            Integer num2 = c6s3.A02;
                            if (num2 != null) {
                                linkedHashMap.put("offset_from_bottom", num2);
                            }
                            Long lValueOf2 = c6s3.A07;
                            if (lValueOf2 != null) {
                                linkedHashMap.put("consistent_thread_fbid", lValueOf2);
                            }
                            Integer num3 = c6s3.A04;
                            if (num3 != null) {
                                linkedHashMap.put("send_status", num3);
                            }
                            Integer num4 = c6s3.A05;
                            if (num4 != null) {
                                linkedHashMap.put("xma_content_type", num4);
                            }
                            String str2 = c6s3.A08;
                            if (str2 != null) {
                                linkedHashMap.put("att_local_id", str2);
                            }
                            Integer num5 = c6s3.A01;
                            if (num5 != null) {
                                linkedHashMap.put(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.ATTACHMENT_TYPE, num5);
                            }
                            if (!threadKey2.A15()) {
                                lValueOf2 = Long.valueOf(threadKey2.A0w());
                            }
                            if (lValueOf2 != null) {
                                linkedHashMap.put("thread_fbid", lValueOf2);
                            }
                        }
                        String str3 = abstractC187088rA.A05.A06;
                        C24750yX.A0C(str3);
                        lA0g = AbstractC18180ln.A0g(str3);
                        if (lA0g == null) {
                            boolean z3 = lA0g.longValue() == 156025504001094L;
                            linkedHashMap.put("is_from_meta_ai", Boolean.valueOf(z3));
                        }
                    } else {
                        if ((interfaceC164647mX instanceof C6EA) || (interfaceC164647mX instanceof C113935Wc)) {
                            str = "ThreadSticker";
                        } else if (interfaceC164647mX instanceof C6EL) {
                            str = "ThreadStoryReply";
                        } else if (interfaceC164647mX instanceof C113955Wf) {
                            str = "ThreadXMA";
                        } else if (interfaceC164647mX instanceof C113945We) {
                            str = "ThreadVideo";
                        }
                        AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                        z = abstractC187088rA2.A0F;
                        linkedHashMap.put("is-self-sent", Boolean.valueOf(z));
                        linkedHashMap.put("media_load_source", str);
                        if (zA19) {
                        }
                        if (z) {
                        }
                        c6s3 = (C6S3) interfaceC164647mX.B09(C6AA.A00);
                        if (c6s3 != null) {
                        }
                        String str32 = abstractC187088rA2.A05.A06;
                        C24750yX.A0C(str32);
                        lA0g = AbstractC18180ln.A0g(str32);
                        if (lA0g == null) {
                        }
                    }
                }
                if (i > 0) {
                    linkedHashMap.put("view_group_size", Integer.valueOf(i));
                    if (i == 1) {
                        linkedHashMap.put("view_mos_join_id", C18O.A0e());
                    }
                }
                linkedHashMap.put("mimeType", c83b.A07);
                linkedHashMap.put("is_hd", Boolean.valueOf(c83b.A08));
                String str4 = c83b.A06;
                if (str4 != null) {
                    linkedHashMap.put("media_load_source", str4);
                }
                Integer num6 = c83b.A02;
                if (num6 != null) {
                    linkedHashMap.put("tam_media_load_from", num6);
                }
                Integer num7 = c83b.A03;
                if (num7 != null) {
                    linkedHashMap.put("resolution_code", num7);
                }
                Long l3 = c83b.A04;
                if (l3 != null) {
                    linkedHashMap.put("consistent_thread_fbid", l3);
                }
                Long l4 = c83b.A05;
                if (l4 != null) {
                    linkedHashMap.put("thread_fbid", l4);
                }
                Boolean bool3 = c83b.A00;
                if (bool3 != null) {
                    linkedHashMap.put("is_ephemeral", bool3);
                }
                Integer num8 = c83b.A01;
                if (num8 != null) {
                    linkedHashMap.put(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.ATTACHMENT_TYPE, num8);
                }
                return linkedHashMap;
            }

            /* JADX WARN: Removed duplicated region for block: B:45:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x004a  */
            @Override // p000X.InterfaceC147926v3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Map AyZ(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, Photo photo) {
                Uri uriA04;
                String scheme;
                int i;
                Integer num;
                String scheme2;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(photo, 1);
                Integer numValueOf = null;
                try {
                    uriA04 = C0C4.A04(photo.A0G);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
                String str = photo.A0F;
                C24750yX.A0C(str);
                boolean z = photo.A0L;
                if (uriA04 != null) {
                    if (C66I.A01(uriA04) && (scheme2 = uriA04.getScheme()) != null) {
                        boolean zEquals = scheme2.equals(DGWRegionHintManager.SERVICE_KEY_MSYS);
                        i = 1;
                        if (zEquals) {
                            num = C0RG.A01;
                        }
                        if (1 - num.intValue() != 0) {
                        }
                        numValueOf = Integer.valueOf(i);
                    } else if (C66I.A01(uriA04) && (scheme = uriA04.getScheme()) != null) {
                        boolean zEquals2 = scheme.equals("content");
                        i = 1;
                        if (zEquals2) {
                            num = C0RG.A0C;
                            if (1 - num.intValue() != 0) {
                                i = 3;
                            }
                            numValueOf = Integer.valueOf(i);
                        }
                    }
                }
                return AyY(fbUserSession, interfaceC164647mX, new C83B(numValueOf, null, str, z), 0);
            }

            @Override // p000X.InterfaceC147926v3
            public void D5R(boolean z, long j) {
                this.A00 = Boolean.valueOf(z);
                this.A01 = Long.valueOf(j);
            }
        };
        lruCache.put(threadKey2, c147946v5);
        return c147946v5;
    }
}
