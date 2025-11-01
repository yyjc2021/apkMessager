package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.ClearAttachmentEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.RemoveAttachmentEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ActivateGalleryEvent;
import com.facebook.xapp.messaging.composer.gallery.event.AddToGalleryItemEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryCloseLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryCollapsedLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryExpandedLoggingEvent;
import com.facebook.xapp.messaging.composer.multipicker.event.ActivateMultipickerEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6y8 */
/* loaded from: classes4.dex */
public final class C149696y8 implements InterfaceC164527mK {
    public C0M4 A00;
    public C0M4 A01;
    public HashSet A02;
    public boolean A03;
    public final int A04;
    public final FbUserSession A05;
    public final C113775Vj A06;
    public final InterfaceC163017jl A07;
    public final C22423AlN A08;
    public final InterfaceC163027jm A09;
    public final C149666y5 A0A;
    public final C149686y7 A0B;
    public final C146906tL A0C = new C146906tL();
    public final C146906tL A0D;
    public final InterfaceC36410HRk A0E;
    public final C142506lZ A0F;
    public final String A0G;
    public final InterfaceC12750aj A0H;
    public final boolean A0I;

    public C149696y8(C149636y2 c149636y2) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = 0;
        this.A0D = c146906tL;
        this.A0E = c149636y2.A08;
        this.A06 = c149636y2.A02;
        InterfaceC12750aj interfaceC12750aj = c149636y2.A0B;
        Object obj = interfaceC12750aj;
        if (interfaceC12750aj != null) {
            this.A0H = interfaceC12750aj;
            C149666y5 c149666y5 = c149636y2.A06;
            obj = c149666y5;
            if (c149666y5 != null) {
                this.A0A = c149666y5;
                this.A07 = c149636y2.A03;
                boolean z = c149636y2.A0C;
                Object objValueOf = Boolean.valueOf(z);
                obj = objValueOf;
                if (objValueOf != null) {
                    this.A0I = z;
                    String str = c149636y2.A0A;
                    obj = str;
                    if (str != null) {
                        this.A0G = str;
                        this.A08 = c149636y2.A04;
                        InterfaceC163027jm interfaceC163027jm = c149636y2.A05;
                        obj = interfaceC163027jm;
                        if (interfaceC163027jm != null) {
                            this.A09 = interfaceC163027jm;
                            this.A0F = c149636y2.A09;
                            this.A0B = c149636y2.A07;
                            int i = c149636y2.A00;
                            Object objValueOf2 = Integer.valueOf(i);
                            obj = objValueOf2;
                            if (objValueOf2 != null) {
                                this.A04 = i;
                                FbUserSession fbUserSession = c149636y2.A01;
                                obj = fbUserSession;
                                if (fbUserSession != null) {
                                    this.A05 = fbUserSession;
                                    this.A02 = null;
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        Preconditions.checkNotNull(obj);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A03) {
            return;
        }
        Context context = c137236bs.A00;
        this.A00 = new C271918d(context, 69434);
        this.A01 = new C271918d(context, 68504);
        Object c125535vX = this.A08;
        C146906tL c146906tL = this.A0C;
        C146906tL c146906tL2 = this.A0D;
        C24750yX.A0G(c146906tL, 1);
        C24750yX.A0G(c146906tL2, 2);
        if (c125535vX == null) {
            c125535vX = new C125535vX(new Function1[0]);
        }
        c146906tL.A00 = c125535vX;
        c146906tL2.A00 = 0;
        this.A03 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C75p.class, ClearAttachmentEvent.class, AnonymousClass776.class, ActivateMultipickerEvent.class, SendRemoteMediaEvent.class, BackPressEvent.class, ActivateGalleryEvent.class, DrawerExpandStatusChangedEvent.class, ActivateEvent.class, RemoveAttachmentEvent.class, ResumeActivityEvent.class, SelectionChangedGalleryEvent.class, AnonymousClass774.class, AddToGalleryItemEvent.class));
        this.A02 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "GalleryPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        LinkedHashMap linkedHashMap;
        Object obj;
        C7m4 c7m4;
        ImmutableList immutableList;
        ComposerEvent composerEvent2;
        if (composerEvent instanceof ActivateGalleryEvent) {
            A00(c137236bs);
            AbstractC149646y3.A01(this.A05, interfaceC1518978u, c137236bs, this.A0B, (C70F) InterfaceC1518978u.A00(interfaceC1518978u, C70F.class));
            return;
        }
        if (composerEvent instanceof ActivateMultipickerEvent) {
            A00(c137236bs);
            return;
        }
        if (composerEvent instanceof SelectionChangedGalleryEvent) {
            A00(c137236bs);
            AbstractC149646y3.A04(c137236bs, (SelectionChangedGalleryEvent) composerEvent, this.A0D);
            return;
        }
        if (composerEvent instanceof ActivateEvent) {
            A00(c137236bs);
            AbstractC149646y3.A02(interfaceC1518978u, c137236bs, this.A0B, (C70F) interfaceC1518978u.AW9(C70F.class));
            return;
        }
        if (composerEvent instanceof AnonymousClass774) {
            A00(c137236bs);
            InterfaceC163027jm interfaceC163027jm = this.A09;
            InterfaceC12750aj interfaceC12750aj = this.A0H;
            AbstractC149646y3.A03(c137236bs, (C22423AlN) this.A0C.A00, interfaceC163027jm, (AnonymousClass774) composerEvent, interfaceC12750aj);
            return;
        }
        if (composerEvent instanceof AddToGalleryItemEvent) {
            A00(c137236bs);
            AddToGalleryItemEvent addToGalleryItemEvent = (AddToGalleryItemEvent) composerEvent;
            InterfaceC163017jl interfaceC163017jl = this.A07;
            boolean zA0U = C24750yX.A0U(addToGalleryItemEvent, interfaceC163017jl);
            ImmutableList immutableList2 = addToGalleryItemEvent.A00;
            C24750yX.A0G(immutableList2, 0);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableList2.iterator();
            while (it.hasNext()) {
                GalleryMediaItem galleryMediaItem = (GalleryMediaItem) it.next();
                C24750yX.A0F(galleryMediaItem);
                builder.add((Object) C7VJ.A00(galleryMediaItem, zA0U));
            }
            interfaceC163017jl.Bd3(C1C4.A01(builder));
            return;
        }
        if (composerEvent instanceof AnonymousClass776) {
            A00(c137236bs);
            C8AN c8an = (C8AN) this.A00.get();
            C8AO c8ao = (C8AO) this.A01.get();
            FbUserSession fbUserSession = this.A05;
            C113775Vj c113775Vj = this.A06;
            String str = this.A0G;
            int i = this.A04;
            AbstractC149646y3.A00(fbUserSession, c113775Vj, interfaceC1518978u, c137236bs, (AnonymousClass776) composerEvent, this.A0B, (C70F) InterfaceC1518978u.A00(interfaceC1518978u, C70F.class), c8ao, c8an, this.A0E, str, i, this.A0I);
            return;
        }
        if (composerEvent instanceof BackPressEvent) {
            A00(c137236bs);
            C149666y5 c149666y5 = this.A0A;
            C149686y7 c149686y7 = this.A0B;
            C70F c70f = (C70F) interfaceC1518978u.AW9(C70F.class);
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(c149666y5, 1);
            C24750yX.A0G(c70f, 4);
            if (c70f.A06) {
                if (!c149666y5.A00()) {
                    C157887an c157887an = new C157887an(c70f);
                    c157887an.A06 = false;
                    interfaceC1518978u.Cvj(new C70F(c157887an));
                    AbstractC167517se.A02(c137236bs, GalleryCloseLoggingEvent.A00);
                    if (c149686y7 != null) {
                        AbstractC93754aD.A17(c149686y7.A00);
                        C143536nK c143536nK = c149686y7.A03.A02;
                        if (c143536nK != null) {
                            c143536nK.A00(false);
                        }
                    }
                }
                AbstractC167517se.A00(c137236bs);
                return;
            }
            return;
        }
        if (composerEvent instanceof ResumeActivityEvent) {
            A00(c137236bs);
            FbUserSession fbUserSession2 = this.A05;
            C70F c70f2 = (C70F) interfaceC1518978u.AW9(C70F.class);
            C146906tL c146906tL = this.A0D;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(fbUserSession2, 1);
            C24750yX.A0G(c70f2, 2);
            C24750yX.A0G(c146906tL, 3);
            if (c70f2.A06) {
                AbstractC167517se.A02(c137236bs, C7VN.A00(C70F.class));
            }
            Number number = (Number) c146906tL.A00;
            if (number == null || number.intValue() <= 0) {
                return;
            }
            ((C200089dB) C1C7.A05(fbUserSession2, 69573)).A01.clear();
            return;
        }
        if (composerEvent instanceof C75p) {
            A00(c137236bs);
            C142506lZ c142506lZ = this.A0F;
            if (c142506lZ != null) {
                c142506lZ.Clo();
                return;
            }
            return;
        }
        if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
            A00(c137236bs);
            DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
            C70F c70f3 = (C70F) InterfaceC1518978u.A00(interfaceC1518978u, C70F.class);
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0H(drawerExpandStatusChangedEvent, 1, c70f3);
            if (c70f3.A06) {
                boolean z = drawerExpandStatusChangedEvent.isExpanded;
                C157887an c157887an2 = new C157887an(c70f3);
                if (z) {
                    c157887an2.A07 = true;
                    interfaceC1518978u.Cvj(new C70F(c157887an2));
                    composerEvent2 = GalleryExpandedLoggingEvent.A00;
                } else {
                    c157887an2.A07 = false;
                    interfaceC1518978u.Cvj(new C70F(c157887an2));
                    composerEvent2 = GalleryCollapsedLoggingEvent.A00;
                }
                AbstractC167517se.A02(c137236bs, composerEvent2);
                return;
            }
            return;
        }
        if (composerEvent instanceof RemoveAttachmentEvent) {
            A00(c137236bs);
            RemoveAttachmentEvent removeAttachmentEvent = (RemoveAttachmentEvent) composerEvent;
            C142506lZ c142506lZ2 = this.A0F;
            C24750yX.A0G(removeAttachmentEvent, 0);
            if (c142506lZ2 != null) {
                Uri uri = removeAttachmentEvent.A00;
                synchronized (c142506lZ2) {
                    linkedHashMap = c142506lZ2.A03;
                    obj = linkedHashMap.get(uri);
                }
                if (obj != null) {
                    GalleryMediaItem galleryMediaItem2 = (GalleryMediaItem) obj;
                    C24750yX.A0G(galleryMediaItem2, 0);
                    synchronized (c142506lZ2) {
                        if (linkedHashMap.remove(galleryMediaItem2.A06) != null) {
                            C142506lZ.A01(galleryMediaItem2, c142506lZ2, false);
                        }
                        C142506lZ.A02(c142506lZ2);
                        c7m4 = c142506lZ2.A00;
                        immutableList = c142506lZ2.A02;
                    }
                    if (c7m4 != null) {
                        c7m4.CY6(immutableList);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (composerEvent instanceof ClearAttachmentEvent) {
            A00(c137236bs);
            C142506lZ c142506lZ3 = this.A0F;
            if (c142506lZ3 != null) {
                c142506lZ3.A04();
                return;
            }
            return;
        }
        if (composerEvent instanceof SendRemoteMediaEvent) {
            A00(c137236bs);
            C8AN c8an2 = (C8AN) this.A00.get();
            C8AO c8ao2 = (C8AO) this.A01.get();
            SendRemoteMediaEvent sendRemoteMediaEvent = (SendRemoteMediaEvent) composerEvent;
            FbUserSession fbUserSession3 = this.A05;
            C113775Vj c113775Vj2 = this.A06;
            String str2 = this.A0G;
            int i2 = this.A04;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0J(1, c8an2, c8ao2, sendRemoteMediaEvent, fbUserSession3);
            C24750yX.A0G(str2, 6);
            MediaResource mediaResource = sendRemoteMediaEvent.A00;
            AbstractC93734aB.A1F(16436).execute(new RunnableC21661AVh(fbUserSession3, C273318u.A00(101085), c113775Vj2, mediaResource, c137236bs, c8ao2, c8an2, str2, i2));
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}
