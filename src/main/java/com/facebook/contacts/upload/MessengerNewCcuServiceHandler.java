package com.facebook.contacts.upload;

import android.os.Bundle;
import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.contacts.server.UploadContactsResult;
import com.facebook.fbservice.service.OperationResult;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC56223RyW;
import p000X.AnonymousClass001;
import p000X.C30281Mz;
import p000X.C57218Sj3;
import p000X.InterfaceC76673fl;
import p000X.UB2;

/* loaded from: classes9.dex */
public final class MessengerNewCcuServiceHandler implements UB2 {
    public C57218Sj3 A00;
    public UploadContactsResult A01;
    public C30281Mz A02;
    public OperationResult A03;
    public InterfaceC76673fl A04;
    public Boolean A05;
    public int A06;

    @Override // p000X.UB2
    public void BrF(Bundle bundle) {
    }

    @Override // p000X.UB2
    public void BrG(Bundle bundle) {
        ImmutableList immutableList;
        if (this.A02 != null) {
            UploadContactsResult uploadContactsResult = (UploadContactsResult) bundle.getParcelable("matched_contact");
            this.A01 = uploadContactsResult;
            this.A02.A00(OperationResult.A05(ContactsUploadState.A00(bundle.getInt("processed_contact_count"), (uploadContactsResult == null || (immutableList = uploadContactsResult.A00) == null) ? 0 : immutableList.size(), this.A06)));
        }
    }

    @Override // p000X.UB2
    public void Bvz(Bundle bundle) {
    }

    @Override // p000X.UB2
    public void Bw0(Bundle bundle) {
    }

    @Override // p000X.UB2
    public synchronized void Byh(Bundle bundle) {
    }

    @Override // p000X.UB2
    public void Byi(Bundle bundle) {
        ImmutableList immutableList;
        if (!bundle.getBoolean("full_upload") || this.A02 == null) {
            return;
        }
        UploadContactsResult uploadContactsResult = (UploadContactsResult) bundle.getParcelable("matched_contact");
        this.A01 = uploadContactsResult;
        this.A02.A00(OperationResult.A05(ContactsUploadState.A00(bundle.getInt("processed_contact_count"), (uploadContactsResult == null || (immutableList = uploadContactsResult.A00) == null) ? 0 : immutableList.size(), this.A06)));
    }

    @Override // p000X.UB2
    public void CLo(Bundle bundle) {
    }

    @Override // p000X.UB2
    public synchronized void CLp(Bundle bundle) {
        this.A03 = OperationResult.A05(this.A01);
        this.A05 = AnonymousClass001.A0K();
        notify();
    }

    @Override // p000X.UB2
    public void CLq(Bundle bundle) {
    }

    @Override // p000X.UB2
    public void CW9(Bundle bundle) {
        int i = bundle.getInt(AbstractC56223RyW.A00(193));
        this.A06 = i;
        C30281Mz c30281Mz = this.A02;
        if (c30281Mz != null) {
            c30281Mz.A00(OperationResult.A05(ContactsUploadState.A00(0, 0, i)));
        }
    }

    @Override // p000X.UB2
    public synchronized void CcW(Bundle bundle) {
        this.A03 = new OperationResult(AnonymousClass001.A0P(bundle.getString("failure_reason")));
        this.A05 = AnonymousClass001.A0K();
        notify();
    }
}
