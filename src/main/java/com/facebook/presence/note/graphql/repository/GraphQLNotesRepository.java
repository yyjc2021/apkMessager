package com.facebook.presence.note.graphql.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceFetcher;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceMutator;
import com.facebook.presence.note.graphql.fetcher.GraphQLNotesFetcher;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000X.AbstractC065506r;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC32580FQe;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass214;
import p000X.BTS;
import p000X.C065606s;
import p000X.C06q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C28997Dkn;
import p000X.C31740Erf;
import p000X.C31779EtF;
import p000X.C32309FAl;
import p000X.C32310FAm;
import p000X.C32311FAn;
import p000X.C32935FfR;
import p000X.C35697Gyv;
import p000X.C35791gc;
import p000X.EB7;
import p000X.ECG;
import p000X.EnumC25957CLd;
import p000X.EnumC81683qh;
import p000X.FhE;
import p000X.GDG;
import p000X.HIZ;
import p000X.HMB;
import p000X.HOJ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17960lN;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GraphQLNotesRepository implements EB7 {
    public long A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C35791gc A09;
    public Set A0A;
    public ReentrantReadWriteLock A0B;

    private final void A00() {
        ReentrantReadWriteLock.ReadLock lock = this.A0B.readLock();
        lock.lock();
        try {
            for (HOJ hoj : this.A0A) {
                FhE fhE = (FhE) C273418w.A0D(this.A06);
                lock = fhE.A04.readLock();
                lock.lock();
                List listA17 = ECG.A17(fhE.A03);
                lock.unlock();
                hoj.CHq(listA17);
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.EB7
    public void ANa(long j) {
        int readHoldCount;
        Object next;
        Note note;
        FhE fhE = (FhE) C273418w.A0D(this.A06);
        ReentrantReadWriteLock reentrantReadWriteLock = fhE.A04;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Map map = fhE.A03;
            Iterator itA0u = C18O.A0u(map);
            while (true) {
                if (itA0u.hasNext()) {
                    next = itA0u.next();
                    if (((NoteWithUserInfo) next).A00.A05 == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) next;
            if (noteWithUserInfo != null && (note = noteWithUserInfo.A00) != null) {
                map.remove(new GDG(note.A06));
            }
            if (noteWithUserInfo != null) {
                A00();
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x006f  */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ANc(FbUserSession fbUserSession, Note note, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        NoteWithUserInfo noteWithUserInfoA01;
        GraphQLNotesRepository graphQLNotesRepository;
        if (C28997Dkn.A00(2, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 2);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            noteWithUserInfoA01 = ((FhE) C273418w.A0D(this.A06)).A01(note.A06);
            if (noteWithUserInfoA01 != null) {
                A00();
            }
            GraphQLNotesMutator graphQLNotesMutator = (GraphQLNotesMutator) C273418w.A0D(this.A08);
            long j = note.A05;
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = noteWithUserInfoA01;
            c28997Dkn.A00 = 1;
            objA01 = graphQLNotesMutator.A01(fbUserSession, c28997Dkn, j);
            if (objA01 == c0ay) {
                return c0ay;
            }
            graphQLNotesRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            noteWithUserInfoA01 = (NoteWithUserInfo) c28997Dkn.A02;
            graphQLNotesRepository = (GraphQLNotesRepository) c28997Dkn.A01;
            C0AX.A01(objA01);
        }
        if (noteWithUserInfoA01 != null && (objA01 instanceof C32309FAl)) {
            ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A03(noteWithUserInfoA01);
            graphQLNotesRepository.A00();
        }
        return objA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x002a  */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATX(NotesAudienceListType notesAudienceListType, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        Object obj;
        GraphQLNotesRepository graphQLNotesRepository;
        List list;
        C31779EtF c31779EtF;
        List list2;
        if (C28997Dkn.A00(3, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C32935FfR c32935FfR = (C32935FfR) C273418w.A0D(this.A02);
            long j = this.A00;
            C24750yX.A0G(notesAudienceListType, 0);
            ReentrantReadWriteLock.ReadLock lock = c32935FfR.A05.readLock();
            lock.lock();
            try {
                if (C065606s.A03(C065606s.A05(AbstractC065506r.A03(C06q.A05, C273418w.A01(c32935FfR.A02)), c32935FfR.A00), j) <= 0) {
                    int iOrdinal = notesAudienceListType.ordinal();
                    if (iOrdinal == 0) {
                        list = c32935FfR.A03;
                        c31779EtF = new C31779EtF();
                    } else {
                        if (iOrdinal != 1) {
                            throw C18N.A16();
                        }
                        list = c32935FfR.A04;
                        c31779EtF = new C31779EtF();
                    }
                    c31779EtF.A00 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj = c31779EtF;
                } else {
                    obj = C35697Gyv.A00;
                }
                lock.unlock();
                if (obj instanceof C31779EtF) {
                    return ((C31779EtF) obj).A00;
                }
                try {
                    GraphQLNotesCustomAudienceFetcher graphQLNotesCustomAudienceFetcher = (GraphQLNotesCustomAudienceFetcher) C273418w.A0D(this.A03);
                    c28997Dkn.A01 = this;
                    c28997Dkn.A02 = notesAudienceListType;
                    c28997Dkn.A00 = 1;
                    objA00 = graphQLNotesCustomAudienceFetcher.A00(c28997Dkn);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    graphQLNotesRepository = this;
                } catch (Exception e) {
                    e = e;
                    graphQLNotesRepository = this;
                    ((AnonymousClass214) C273418w.A0D(graphQLNotesRepository.A05)).A01("GraphQLNotesRepository", "Failed to fetch custom audience", e);
                    return null;
                }
            } finally {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            notesAudienceListType = (NotesAudienceListType) c28997Dkn.A02;
            graphQLNotesRepository = (GraphQLNotesRepository) c28997Dkn.A01;
            try {
                C0AX.A01(objA00);
            } catch (Exception e2) {
                e = e2;
                ((AnonymousClass214) C273418w.A0D(graphQLNotesRepository.A05)).A01("GraphQLNotesRepository", "Failed to fetch custom audience", e);
                return null;
            }
        }
        BTS bts = (BTS) objA00;
        if (bts != null) {
            ((C32935FfR) C273418w.A0D(graphQLNotesRepository.A02)).A00(bts);
        }
        C32935FfR c32935FfR2 = (C32935FfR) C273418w.A0D(graphQLNotesRepository.A02);
        C24750yX.A0G(notesAudienceListType, 0);
        c32935FfR2.A05.readLock().lock();
        try {
            int iOrdinal2 = notesAudienceListType.ordinal();
            if (iOrdinal2 == 0) {
                list2 = c32935FfR2.A03;
            } else {
                if (iOrdinal2 != 1) {
                    throw C18N.A16();
                }
                list2 = c32935FfR2.A04;
            }
            return list2;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0063  */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATj(InterfaceC09350Kg interfaceC09350Kg, long j) {
        HIZ hiz;
        GraphQLNotesRepository graphQLNotesRepository;
        Object next;
        if (HIZ.A01(3, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(this, interfaceC09350Kg, 3);
            }
        }
        Object objA02 = hiz.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = hiz.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            GraphQLNotesFetcher graphQLNotesFetcher = (GraphQLNotesFetcher) C273418w.A0D(this.A07);
            hiz.A02 = this;
            hiz.A01 = j;
            hiz.A00 = 1;
            objA02 = graphQLNotesFetcher.A02(hiz, j);
            if (objA02 == c0ay) {
                return c0ay;
            }
            graphQLNotesRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            j = hiz.A01;
            graphQLNotesRepository = (GraphQLNotesRepository) hiz.A02;
            C0AX.A01(objA02);
        }
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) objA02;
        if (noteWithUserInfo != null) {
            ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A03(noteWithUserInfo);
        }
        FhE fhE = (FhE) C273418w.A0D(graphQLNotesRepository.A06);
        ReentrantReadWriteLock.ReadLock lock = fhE.A04.readLock();
        lock.lock();
        try {
            Iterator itA0u = C18O.A0u(fhE.A03);
            while (true) {
                if (!itA0u.hasNext()) {
                    next = null;
                    break;
                }
                next = itA0u.next();
                if (((NoteWithUserInfo) next).A00.A05 == j) {
                    break;
                }
            }
            NoteWithUserInfo noteWithUserInfo2 = (NoteWithUserInfo) next;
            return noteWithUserInfo2 != null ? noteWithUserInfo2.A00 : null;
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0093 A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #0 {all -> 0x00c8, blocks: (B:61:0x005b, B:63:0x006a, B:65:0x006e, B:70:0x008b, B:71:0x0093), top: B:86:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00bc  */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATk(InterfaceC09350Kg interfaceC09350Kg, long j) {
        HIZ hiz;
        Object obj;
        GraphQLNotesRepository graphQLNotesRepository;
        Note note;
        if (HIZ.A01(4, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(this, interfaceC09350Kg, 4);
            }
        }
        Object objA03 = hiz.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = hiz.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            FhE fhE = (FhE) C273418w.A0D(this.A06);
            long j2 = this.A00;
            ReentrantReadWriteLock.ReadLock lock = fhE.A04.readLock();
            lock.lock();
            try {
                NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) fhE.A03.get(new GDG(j));
                if (noteWithUserInfo == null || (note = noteWithUserInfo.A00) == null) {
                    obj = C35697Gyv.A00;
                    lock.unlock();
                    if (!(obj instanceof C31779EtF)) {
                        return ((C31779EtF) obj).A00;
                    }
                    GraphQLNotesFetcher graphQLNotesFetcher = (GraphQLNotesFetcher) C273418w.A0D(this.A07);
                    hiz.A02 = this;
                    hiz.A01 = j;
                    hiz.A00 = 1;
                    objA03 = graphQLNotesFetcher.A03(hiz, j);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    graphQLNotesRepository = this;
                } else {
                    if (C065606s.A03(C065606s.A05(AbstractC065506r.A03(C06q.A05, C273418w.A01(fhE.A02)), fhE.A00), j2) <= 0) {
                        C31779EtF c31779EtF = new C31779EtF();
                        c31779EtF.A00 = note;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj = c31779EtF;
                    }
                    lock.unlock();
                    if (!(obj instanceof C31779EtF)) {
                    }
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            j = hiz.A01;
            graphQLNotesRepository = (GraphQLNotesRepository) hiz.A02;
            C0AX.A01(objA03);
        }
        NoteWithUserInfo noteWithUserInfo2 = (NoteWithUserInfo) objA03;
        if (noteWithUserInfo2 != null) {
            ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A03(noteWithUserInfo2);
        }
        return ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A00(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x008c  */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATl(InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        Integer num;
        GraphQLNotesRepository graphQLNotesRepository;
        if (C28995Dkl.A00(31, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 31);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            HMB hmbA02 = ((FhE) C273418w.A0D(this.A06)).A02(this.A00);
            if (hmbA02 instanceof C31779EtF) {
                return ((C31779EtF) hmbA02).A00;
            }
            GraphQLNotesFetcher graphQLNotesFetcher = (GraphQLNotesFetcher) C273418w.A0D(this.A07);
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            AtomicBoolean atomicBoolean = graphQLNotesFetcher.A03;
            if (atomicBoolean.get()) {
                atomicBoolean.set(false);
                num = C0RG.A01;
            } else {
                num = C0RG.A0N;
            }
            objA00 = GraphQLNotesFetcher.A00(graphQLNotesFetcher, num, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
            graphQLNotesRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLNotesRepository = (GraphQLNotesRepository) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        if (((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A04((List) objA00)) {
            graphQLNotesRepository.A00();
        }
        FhE fhE = (FhE) C273418w.A0D(graphQLNotesRepository.A06);
        ReentrantReadWriteLock.ReadLock lock = fhE.A04.readLock();
        lock.lock();
        try {
            return ECG.A17(fhE.A03);
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0069  */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATm(InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        GraphQLNotesRepository graphQLNotesRepository;
        if (C28995Dkl.A00(32, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 32);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (!(((FhE) C273418w.A0D(this.A06)).A02(this.A00) instanceof C31779EtF)) {
                GraphQLNotesFetcher graphQLNotesFetcher = (GraphQLNotesFetcher) C273418w.A0D(this.A07);
                c28995Dkl.A01 = this;
                c28995Dkl.A00 = 1;
                objA00 = GraphQLNotesFetcher.A00(graphQLNotesFetcher, C0RG.A0C, c28995Dkl);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                graphQLNotesRepository = this;
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        graphQLNotesRepository = (GraphQLNotesRepository) c28995Dkl.A01;
        C0AX.A01(objA00);
        if (((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A04((List) objA00)) {
            graphQLNotesRepository.A00();
        }
        return C0Es.A00;
    }

    @Override // p000X.EB7
    public Note B2P(Long l) {
        if (l != null) {
            return ((FhE) C273418w.A0D(this.A06)).A00(l.longValue());
        }
        return null;
    }

    @Override // p000X.EB7
    public void CmL(HOJ hoj) {
        int readHoldCount;
        C24750yX.A0G(hoj, 0);
        int i = 0;
        ((AnonymousClass214) C273418w.A0D(this.A05)).A02("GraphQLNotesRepository", "registerForChanges()", new Object[0]);
        ReentrantReadWriteLock reentrantReadWriteLock = this.A0B;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.A0A.add(hoj);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015e  */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object D1o(EnumC81683qh enumC81683qh, C31740Erf c31740Erf, NotesAudienceControlType notesAudienceControlType, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        List listA1R;
        NoteWithUserInfo noteWithUserInfo;
        GraphQLNotesRepository graphQLNotesRepository = this;
        if (C28997Dkn.A00(4, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(graphQLNotesRepository, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            User userA0Y = C18P.A0Y();
            long jA0B = AbstractC22358AkJ.A0B(userA0Y);
            BasicEmoji basicEmoji = new BasicEmoji("default_emoji");
            String str2 = c31740Erf.A0F;
            if (str2 == null) {
                str2 = "";
            }
            long jNow = ((InterfaceC17960lN) C272118f.A01(131160)).now() + c31740Erf.A00;
            NoteTypeEnum noteTypeEnum = c31740Erf.A02;
            Long l = c31740Erf.A07;
            long jLongValue = l != null ? l.longValue() : 0L;
            String str3 = c31740Erf.A0E;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c31740Erf.A0C;
            if (str4 == null) {
                str4 = "";
            }
            Long l2 = c31740Erf.A09;
            long jLongValue2 = l2 != null ? l2.longValue() : 0L;
            String str5 = c31740Erf.A0D;
            if (str5 == null) {
                str5 = "";
            }
            List<MentionData> list = c31740Erf.A0H;
            if (list != null) {
                listA1R = AnonymousClass177.A1R(list);
                for (MentionData mentionData : list) {
                    listA1R.add(new NoteMentionEntry(mentionData.A02, mentionData.A00, mentionData.A01));
                }
            } else {
                listA1R = C17700kr.A00;
            }
            noteWithUserInfo = new NoteWithUserInfo(new Note(c31740Erf.A01, null, noteTypeEnum, c31740Erf.A03, basicEmoji, c31740Erf.A04, null, str2, "", str3, str4, "", str5, listA1R, 0.0d, 0.0f, 0L, jA0B, jNow, 0L, jLongValue, jLongValue2, 0L, 0L, false, false, false, true, false), userA0Y);
            ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A03(noteWithUserInfo);
            graphQLNotesRepository.A00();
            GraphQLNotesMutator graphQLNotesMutator = (GraphQLNotesMutator) C273418w.A0D(graphQLNotesRepository.A08);
            c28997Dkn.A01 = graphQLNotesRepository;
            c28997Dkn.A02 = noteWithUserInfo;
            c28997Dkn.A00 = 1;
            objA00 = graphQLNotesMutator.A00(enumC81683qh, c31740Erf, notesAudienceControlType, str, c28997Dkn);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            noteWithUserInfo = (NoteWithUserInfo) c28997Dkn.A02;
            graphQLNotesRepository = (GraphQLNotesRepository) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        AbstractC32580FQe abstractC32580FQe = (AbstractC32580FQe) objA00;
        if (abstractC32580FQe instanceof C32310FAm) {
            ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A03((NoteWithUserInfo) ((C32310FAm) abstractC32580FQe).A00);
        } else {
            if (!(abstractC32580FQe instanceof C32311FAn)) {
                throw C18N.A16();
            }
            ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A01(noteWithUserInfo.A00.A06);
        }
        graphQLNotesRepository.A00();
        return abstractC32580FQe;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0026  */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object D1p(EnumC25957CLd enumC25957CLd, String str, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C28995Dkl c28995Dkl;
        GraphQLNotesRepository graphQLNotesRepository;
        if (C28995Dkl.A00(33, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 33);
            }
        }
        Object objA02 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            try {
                GraphQLNotesMutator graphQLNotesMutator = (GraphQLNotesMutator) C273418w.A0D(this.A08);
                c28995Dkl.A01 = this;
                c28995Dkl.A00 = 1;
                objA02 = graphQLNotesMutator.A02(enumC25957CLd, c28995Dkl, j);
                if (objA02 == c0ay) {
                    return c0ay;
                }
                graphQLNotesRepository = this;
            } catch (Exception e) {
                e = e;
                graphQLNotesRepository = this;
                ((AnonymousClass214) C273418w.A0D(graphQLNotesRepository.A05)).A01("GraphQLNotesRepository", C18M.A00(741), e);
                return C0Es.A00;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLNotesRepository = (GraphQLNotesRepository) c28995Dkl.A01;
            try {
                C0AX.A01(objA02);
            } catch (Exception e2) {
                e = e2;
                ((AnonymousClass214) C273418w.A0D(graphQLNotesRepository.A05)).A01("GraphQLNotesRepository", C18M.A00(741), e);
                return C0Es.A00;
            }
        }
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) objA02;
        if (noteWithUserInfo != null) {
            ((FhE) C273418w.A0D(graphQLNotesRepository.A06)).A03(noteWithUserInfo);
            graphQLNotesRepository.A00();
        }
        return C0Es.A00;
    }

    @Override // p000X.EB7
    public void DGu(HOJ hoj) {
        int readHoldCount;
        C24750yX.A0G(hoj, 0);
        int i = 0;
        ((AnonymousClass214) C273418w.A0D(this.A05)).A02("GraphQLNotesRepository", "unregisterForChanges()", new Object[0]);
        ReentrantReadWriteLock reentrantReadWriteLock = this.A0B;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.A0A.remove(hoj);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0054 A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:52:0x004d, B:53:0x0050, B:55:0x0054, B:56:0x0060), top: B:64:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0060 A[Catch: Exception -> 0x006f, TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:52:0x004d, B:53:0x0050, B:55:0x0054, B:56:0x0060), top: B:64:0x004d }] */
    @Override // p000X.EB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DHr(NotesAudienceListType notesAudienceListType, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        GraphQLNotesRepository graphQLNotesRepository;
        BTS bts;
        if (C28995Dkl.A00(34, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 34);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        boolean z = true;
        boolean z2 = false;
        if (i2 == 0) {
            C0AX.A01(objA00);
            try {
                GraphQLNotesCustomAudienceMutator graphQLNotesCustomAudienceMutator = (GraphQLNotesCustomAudienceMutator) C273418w.A0D(this.A04);
                c28995Dkl.A01 = this;
                c28995Dkl.A00 = 1;
                objA00 = graphQLNotesCustomAudienceMutator.A00(notesAudienceListType, immutableList, c28995Dkl);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                graphQLNotesRepository = this;
                bts = (BTS) objA00;
                if (bts == null) {
                }
                z2 = z;
            } catch (Exception unused) {
                graphQLNotesRepository = this;
                ((AnonymousClass214) C273418w.A0D(graphQLNotesRepository.A05)).A03("GraphQLNotesRepository", "Failed to update custom audience", new Object[0]);
                return Boolean.valueOf(z2);
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLNotesRepository = (GraphQLNotesRepository) c28995Dkl.A01;
            try {
                C0AX.A01(objA00);
                bts = (BTS) objA00;
                if (bts == null) {
                    ((C32935FfR) C273418w.A0D(graphQLNotesRepository.A02)).A00(bts);
                } else {
                    ((AnonymousClass214) C273418w.A0D(graphQLNotesRepository.A05)).A03("GraphQLNotesRepository", "Failed to update custom audience", new Object[0]);
                    z = false;
                }
                z2 = z;
            } catch (Exception unused2) {
                ((AnonymousClass214) C273418w.A0D(graphQLNotesRepository.A05)).A03("GraphQLNotesRepository", "Failed to update custom audience", new Object[0]);
                return Boolean.valueOf(z2);
            }
        }
        return Boolean.valueOf(z2);
    }
}
