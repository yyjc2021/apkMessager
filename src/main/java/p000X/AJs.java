package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannedString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.ClearAttachmentEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.EditAttachmentEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertAttachmentPreviewEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertPhotoPreviewEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.RemoveAttachmentEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.SendAttachmentEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.HdSelectionChangedEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.send.event.OptimisticMessageCreatedEvent;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AJs implements InterfaceC164527mK {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public HashSet A03;
    public boolean A04;
    public final C146906tL A05;
    public final int A06;
    public final FbUserSession A07;
    public final ThreadKey A08;
    public final C142436lS A09;
    public final C113775Vj A0A;
    public final InterfaceC36410HRk A0B;
    public final EBO A0C;
    public final InterfaceC12750aj A0D;
    public final Function1 A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public AJs(FbUserSession fbUserSession, ThreadKey threadKey, C142436lS c142436lS, C113775Vj c113775Vj, InterfaceC36410HRk interfaceC36410HRk, EBO ebo, InterfaceC12750aj interfaceC12750aj, Function1 function1, int i, boolean z, boolean z2, boolean z3) {
        Boolean boolA0g = C18N.A0g();
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = boolA0g;
        this.A05 = c146906tL;
        this.A0B = interfaceC36410HRk;
        this.A0A = c113775Vj;
        this.A0E = function1;
        Preconditions.checkNotNull(ebo);
        this.A0C = ebo;
        this.A0G = AbstractC165627oS.A1b(z2);
        this.A08 = threadKey;
        Integer numValueOf = Integer.valueOf(i);
        Preconditions.checkNotNull(numValueOf);
        this.A06 = numValueOf.intValue();
        this.A0H = AbstractC165627oS.A1b(z3);
        this.A0F = AbstractC165627oS.A1b(z);
        this.A0D = interfaceC12750aj;
        this.A07 = fbUserSession;
        this.A09 = c142436lS;
        this.A03 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{InsertPhotoPreviewEvent.class, OptimisticMessageCreatedEvent.class, ClearAttachmentEvent.class, SendAttachmentEvent.class, RemoveAttachmentEvent.class, InsertAttachmentPreviewEvent.class, SelectionChangedGalleryEvent.class, HdSelectionChangedEvent.class, EditAttachmentEvent.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AttachmentPreviewPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x026a  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
        InterfaceC164507mI interfaceC164507mI;
        Integer num;
        OL9 ol9;
        boolean z;
        boolean z2;
        String strA0j;
        Integer numValueOf;
        C70x c70x;
        C146906tL c146906tL;
        boolean z3;
        if (composerEvent instanceof SelectionChangedGalleryEvent) {
            SelectionChangedGalleryEvent selectionChangedGalleryEvent = (SelectionChangedGalleryEvent) composerEvent;
            C24750yX.A0I(c137236bs, selectionChangedGalleryEvent);
            GalleryMediaItem galleryMediaItem = selectionChangedGalleryEvent.A02;
            Uri uri = galleryMediaItem.A06;
            C24750yX.A0C(uri);
            AbstractC167517se.A02(c137236bs, !galleryMediaItem.A0B ? new RemoveAttachmentEvent(uri) : new InsertAttachmentPreviewEvent(null, C24750yX.A07(C7VJ.A00(galleryMediaItem, selectionChangedGalleryEvent.A04))));
            return;
        }
        if (composerEvent instanceof HdSelectionChangedEvent) {
            HdSelectionChangedEvent hdSelectionChangedEvent = (HdSelectionChangedEvent) composerEvent;
            c146906tL = this.A05;
            C24750yX.A0I(hdSelectionChangedEvent, c146906tL);
            z3 = hdSelectionChangedEvent.A00;
        } else {
            if (!(composerEvent instanceof InsertAttachmentPreviewEvent)) {
                if (composerEvent instanceof InsertPhotoPreviewEvent) {
                    InsertPhotoPreviewEvent insertPhotoPreviewEvent = (InsertPhotoPreviewEvent) composerEvent;
                    C70x c70x2 = (C70x) InterfaceC1518978u.A00(interfaceC1518978u, C70x.class);
                    FbUserSession fbUserSession = this.A07;
                    C24750yX.A0G(c137236bs, 0);
                    AbstractC165637oT.A1P(insertPhotoPreviewEvent, c70x2, fbUserSession);
                    List list = insertPhotoPreviewEvent.A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((C150016yf) C273418w.A0D(A65.A00)).A00(fbUserSession, (Photo) it.next(), false));
                    }
                    A65.A02(null, c70x2, interfaceC1518978u, c137236bs, arrayListA1R);
                    return;
                }
                if (composerEvent instanceof RemoveAttachmentEvent) {
                    RemoveAttachmentEvent removeAttachmentEvent = (RemoveAttachmentEvent) composerEvent;
                    c70x = (C70x) InterfaceC1518978u.A00(interfaceC1518978u, C70x.class);
                    C24750yX.A0I(removeAttachmentEvent, c70x);
                    Uri uri2 = removeAttachmentEvent.A00;
                    LinkedHashMap linkedHashMap = c70x.A01;
                    if (linkedHashMap.containsKey(uri2)) {
                        num = c70x.A00;
                        ol9 = new OL9(num);
                        ol9.putAll(linkedHashMap);
                        ol9.remove(uri2);
                    }
                    interfaceC1518978u.Cvj(c70x);
                    return;
                }
                if (composerEvent instanceof SendAttachmentEvent) {
                    C70x c70x3 = (C70x) InterfaceC1518978u.A00(interfaceC1518978u, C70x.class);
                    C8AN c8an = (C8AN) this.A00.get();
                    C8AO c8ao = (C8AO) this.A01.get();
                    C136666au c136666au = (C136666au) this.A02.get();
                    ThreadKey threadKey = this.A08;
                    C113775Vj c113775Vj = this.A0A;
                    int i = this.A06;
                    InterfaceC36410HRk interfaceC36410HRk = this.A0B;
                    EBO ebo = this.A0C;
                    boolean z4 = this.A0H;
                    boolean z5 = this.A0G;
                    FbUserSession fbUserSession2 = this.A07;
                    Function1 function1 = this.A0E;
                    boolean z6 = this.A0F;
                    C146906tL c146906tL2 = this.A05;
                    C24750yX.A0G(c137236bs, 0);
                    AbstractC93764aE.A0k(1, c70x3, c8an, c8ao);
                    C18O.A1O(c136666au, 5, threadKey);
                    C24750yX.A0G(ebo, 10);
                    C24750yX.A0G(c146906tL2, 16);
                    Collection collectionValues = c70x3.A01.values();
                    C24750yX.A0C(collectionValues);
                    List listA0m = AbstractC12100Xa.A0m(collectionValues);
                    if (listA0m.isEmpty()) {
                        return;
                    }
                    ArrayList arrayListA1S = AnonymousClass177.A1S(listA0m);
                    Iterator it2 = listA0m.iterator();
                    while (it2.hasNext()) {
                        MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it2);
                        C5VS c5vs = new C5VS();
                        c5vs.A08(mediaResourceA0q);
                        c5vs.A0Q = AnonymousClass001.A1U(c146906tL2.A02()) ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
                        arrayListA1S.add(AbstractC93734aB.A0p(c5vs));
                    }
                    ImmutableList immutableListA00 = C7VL.A00(fbUserSession2, arrayListA1S, z5);
                    CharSequence charSequenceA0A = AbstractC18130li.A0A(ebo.getText());
                    boolean z7 = false;
                    if (charSequenceA0A.length() != 0) {
                        if (threadKey.A16()) {
                            z7 = true;
                            break;
                        }
                        SpannedString spannedStringValueOf = SpannedString.valueOf(charSequenceA0A);
                        C5WC[] c5wcArr = (C5WC[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C5WC.class);
                        if (c5wcArr == null) {
                            c5wcArr = new C5WC[0];
                        }
                        for (C5WC c5wc : c5wcArr) {
                            if (c5wc.A00.A00()) {
                                z7 = true;
                                break;
                            }
                        }
                    }
                    if (z4) {
                        z = z7;
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator<E> it3 = immutableListA00.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        MediaResource mediaResource = (MediaResource) next;
                        if (z7) {
                            C24750yX.A0F(mediaResource);
                            C24750yX.A0G(mediaResource, 0);
                            if (mediaResource.A0R == C5VO.A0G && !mediaResource.A03()) {
                                arrayListA0t.add(next);
                            }
                        }
                        arrayListA0t2.add(next);
                    }
                    if (z) {
                        z2 = arrayListA0t.isEmpty() ? false : true;
                    }
                    ArrayList arrayListA00 = c8ao.A00(arrayListA0t, z2);
                    if (z7) {
                        strA0j = AbstractC93744aC.A0j();
                        numValueOf = 1;
                        Iterator it4 = arrayListA00.iterator();
                        while (it4.hasNext()) {
                            numValueOf = Integer.valueOf(numValueOf.intValue() + ((List) ((BTL) it4.next()).A02).size());
                        }
                    } else {
                        strA0j = null;
                        numValueOf = null;
                    }
                    if (!arrayListA00.isEmpty()) {
                        A65.A01(fbUserSession2, c113775Vj, c137236bs, c8an, interfaceC36410HRk, arrayListA00, A65.A00(threadKey, numValueOf, strA0j, true), function1, i, z6);
                    }
                    ArrayList arrayListA002 = c8ao.A00(arrayListA0t2, false);
                    if (!arrayListA002.isEmpty()) {
                        A65.A01(fbUserSession2, c113775Vj, c137236bs, c8an, interfaceC36410HRk, arrayListA002, A65.A00(threadKey, null, null, false), function1, i, z6);
                    }
                    if (z2) {
                        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA00);
                        Iterator it5 = arrayListA00.iterator();
                        while (it5.hasNext()) {
                            arrayListA1S2.add(((BTL) it5.next()).A00);
                        }
                        c136666au.A00(arrayListA1S2, new C43786Kl8(numValueOf, charSequenceA0A, threadKey, AbstractC93734aB.A1C(c137236bs), strA0j, 5));
                        AbstractC167517se.A02(c137236bs, ClearTextEvent.A00);
                    } else {
                        A65.A03(c137236bs, null, C17700kr.A00, A65.A00(threadKey, numValueOf, strA0j, z7));
                    }
                    Integer num2 = c70x3.A00;
                    interfaceC1518978u.Cvj(new C70x(num2, new OL9(num2)));
                    AbstractC167517se.A02(c137236bs, ClearAttachmentEvent.A00);
                    return;
                }
                if (composerEvent instanceof OptimisticMessageCreatedEvent) {
                    OptimisticMessageCreatedEvent optimisticMessageCreatedEvent = (OptimisticMessageCreatedEvent) composerEvent;
                    C136666au c136666au2 = (C136666au) this.A02.get();
                    C24750yX.A0I(optimisticMessageCreatedEvent, c136666au2);
                    c136666au2.CgG(optimisticMessageCreatedEvent.A00, optimisticMessageCreatedEvent.A01);
                    return;
                }
                if (!(composerEvent instanceof ClearAttachmentEvent)) {
                    if (composerEvent instanceof EditAttachmentEvent) {
                        EditAttachmentEvent editAttachmentEvent = (EditAttachmentEvent) composerEvent;
                        InterfaceC12750aj interfaceC12750aj = this.A0D;
                        C142436lS c142436lS = this.A09;
                        C70x c70x4 = (C70x) InterfaceC1518978u.A00(interfaceC1518978u, C70x.class);
                        C24750yX.A0G(c137236bs, 0);
                        C18O.A1M(editAttachmentEvent, 1, c70x4);
                        Uri uri3 = editAttachmentEvent.A00;
                        C24750yX.A0G(uri3, 0);
                        MediaResource mediaResource2 = (MediaResource) c70x4.A01.get(uri3);
                        if (mediaResource2 == null || c142436lS == null) {
                            return;
                        }
                        Bundle bundleA00 = c142436lS.A00(mediaResource2);
                        bundleA00.putSerializable(C18M.A00(19), Boolean.valueOf(AbstractC40721qH.A00(c137236bs.A00)));
                        if (interfaceC12750aj == null || (interfaceC164507mI = (InterfaceC164507mI) interfaceC12750aj.get()) == null) {
                            return;
                        }
                        interfaceC164507mI.BdN(bundleA00, c137236bs);
                        return;
                    }
                    return;
                }
                C70x c70x5 = (C70x) InterfaceC1518978u.A00(interfaceC1518978u, C70x.class);
                AbstractC93754aD.A1K(c137236bs, c70x5);
                num = c70x5.A00;
                ol9 = new OL9(num);
                c70x = new C70x(num, ol9);
                interfaceC1518978u.Cvj(c70x);
                return;
            }
            InsertAttachmentPreviewEvent insertAttachmentPreviewEvent = (InsertAttachmentPreviewEvent) composerEvent;
            C70x c70x6 = (C70x) InterfaceC1518978u.A00(interfaceC1518978u, C70x.class);
            c146906tL = this.A05;
            AbstractC93764aE.A13(c137236bs, insertAttachmentPreviewEvent, c70x6);
            C24750yX.A0G(c146906tL, 4);
            MediaResource mediaResource3 = insertAttachmentPreviewEvent.A00;
            List list2 = insertAttachmentPreviewEvent.A01;
            A65.A02(mediaResource3, c70x6, interfaceC1518978u, c137236bs, list2);
            z3 = false;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it6 = list2.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        if (AbstractC93734aB.A0q(it6).A0Q == EnumC113715Vc.A04) {
                            z3 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        c146906tL.A00 = Boolean.valueOf(z3);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A04) {
            return;
        }
        Context context = c137236bs.A00;
        this.A00 = new C271918d(context, 69434);
        this.A01 = new C271918d(context, 68504);
        this.A02 = new C271918d(context, 68499);
        C146906tL c146906tL = this.A05;
        C24750yX.A0G(c146906tL, 0);
        c146906tL.A00 = false;
        this.A04 = true;
    }
}
